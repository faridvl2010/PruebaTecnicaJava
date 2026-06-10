package com.empresa.personas.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
// Reemplazar por el paquete real del framework interno donde
// se encuentre definida AbstractDispatchAction
import org.apache.struts.actions.AbstractDispatchAction;

import com.empresa.personas.dto.PersonaResumenDTO;
import com.empresa.personas.service.PantallaService;

public class PantallaAction extends AbstractDispatchAction {

    private final PantallaService service = new PantallaService();

    public ActionForward consultarCantidadPorTipo(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) throws Exception {

        List<PersonaResumenDTO> listaCantidad = service.obtenerCantidadPorTipoDocumento();
        request.setAttribute("listaCantidad", listaCantidad);

        return mapping.findForward("success");
    }

    public ActionForward consultarSalarioPromedio(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) throws Exception {

        List<PersonaResumenDTO> listaPromedio = service.obtenerSalarioPromedioPorEstadoYTipo();
        request.setAttribute("listaPromedio", listaPromedio);

        return mapping.findForward("success");
    }

    public ActionForward actualizarSalario(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) throws Exception {

        int filasActualizadas = service.actualizarSalarioSolterosNuip();
        request.setAttribute("filasActualizadas", filasActualizadas);

        return mapping.findForward("success");
    }
}
