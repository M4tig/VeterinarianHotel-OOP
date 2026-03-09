package hva.app.employee;

import hva.Hotel;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;


/**
 * Show all employees.
 */

class DoShowEmployeesWithResponsability extends Command<Hotel> {

    DoShowEmployeesWithResponsability(Hotel receiver) {
        super(Label.SHOW_EMPLOYEES_RESPONSABILITY, receiver);
    }

    @Override
    protected void execute() throws CommandException {
        _display.popup(_receiver.showEmployeesWithResponsability());
    }

}