package hva.app.vaccine;

import hva.Hotel;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;



/**
 * Shows all Vaccines.
 */
class DoShowVaccinesUsedXTimes extends Command<Hotel> {

    DoShowVaccinesUsedXTimes(Hotel receiver) {
        super(Label.SHOW_VACCINATIONS_X_TIMES, receiver);
        addIntegerField("num", Prompt.vaccinesAppliedTime());
    }

    @Override
    protected final void execute() {
        _display.popup(_receiver.showVaccinesXTimes(integerField("num")));
    }
}