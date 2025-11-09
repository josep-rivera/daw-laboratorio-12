package com.rivera.daw_12.aspect;

import com.rivera.daw_12.entity.Usuario;
import com.rivera.daw_12.repository.UsuarioRepository;
import com.rivera.daw_12.service.BitacoraService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
@RequiredArgsConstructor
public class AuditAspect {

    private final BitacoraService bitacoraService;
    private final UsuarioRepository usuarioRepository;

    // Pointcut para métodos de servicio que crean entidades
    @Pointcut("execution(* com.rivera.daw_12.service.*.guardar(..))")
    public void metodoGuardar() {}

    // Pointcut para métodos de servicio que actualizan entidades
    @Pointcut("execution(* com.rivera.daw_12.service.*.actualizar(..))")
    public void metodoActualizar() {}

    // Pointcut para métodos de servicio que eliminan entidades
    @Pointcut("execution(* com.rivera.daw_12.service.*.eliminar(..))")
    public void metodoEliminar() {}

    // Auditoría para creación
    @AfterReturning(pointcut = "metodoGuardar()", returning = "result")
    public void auditarCreacion(JoinPoint joinPoint, Object result) {
        String tabla = obtenerNombreTabla(joinPoint);
        String accion = String.format("Creó un registro en %s", tabla);
        registrarEnBitacora(accion, tabla, "CREATE");
        log.info("AUDITORÍA: {} - {}", accion, result);
    }

    // Auditoría para actualización
    @AfterReturning(pointcut = "metodoActualizar()", returning = "result")
    public void auditarActualizacion(JoinPoint joinPoint, Object result) {
        String tabla = obtenerNombreTabla(joinPoint);
        Object[] args = joinPoint.getArgs();
        String id = args.length > 0 ? args[0].toString() : "desconocido";
        String accion = String.format("Actualizó el registro ID %s en %s", id, tabla);
        registrarEnBitacora(accion, tabla, "UPDATE");
        log.info("AUDITORÍA: {} - {}", accion, result);
    }

    // Auditoría para eliminación
    @AfterReturning(pointcut = "metodoEliminar()")
    public void auditarEliminacion(JoinPoint joinPoint) {
        String tabla = obtenerNombreTabla(joinPoint);
        Object[] args = joinPoint.getArgs();
        String id = args.length > 0 ? args[0].toString() : "desconocido";
        String accion = String.format("Eliminó el registro ID %s en %s", id, tabla);
        registrarEnBitacora(accion, tabla, "DELETE");
        log.info("AUDITORÍA: {}", accion);
    }

    // Obtener nombre de tabla desde el nombre del servicio
    private String obtenerNombreTabla(JoinPoint joinPoint) {
        String nombreServicio = joinPoint.getSignature().getDeclaringTypeName();
        nombreServicio = nombreServicio.substring(nombreServicio.lastIndexOf('.') + 1);
        return nombreServicio.replace("Service", "").toLowerCase();
    }

    // Registrar en bitácora con usuario autenticado
    private void registrarEnBitacora(String accion, String tabla, String operacion) {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getName())) {
                Usuario usuario = usuarioRepository.findByNombreUsuario(auth.getName())
                        .orElse(null);
                if (usuario != null) {
                    bitacoraService.registrarAccion(usuario, accion, tabla, operacion);
                }
            }
        } catch (Exception e) {
            log.error("Error al registrar en bitácora: {}", e.getMessage());
        }
    }
}