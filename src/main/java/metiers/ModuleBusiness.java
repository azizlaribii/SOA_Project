package metiers;

import entities.Module;
import entities.TypeModule;
import entities.UniteEnseignement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ModuleBusiness {
    private static List<Module> modules;

    public ModuleBusiness() {
        modules = new ArrayList<>();

        UniteEnseignement ue1 = new UniteEnseignement(1, "Informatique", "Dr. Smith", 6, 1);
        UniteEnseignement ue2 = new UniteEnseignement(2, "Mathématiques", "Mme Ines", 5, 1);

        modules.add(new Module("M101", "Algorithmique avancée", 3, 30, TypeModule.PROFESSIONNEL, ue1));
        modules.add(new Module("M102", "Architectures Orientées Services", 3, 21, TypeModule.TRANSVERSAL, ue1));
        modules.add(new Module("M103", "Analyse de données", 4, 25, TypeModule.RECHERCHE, ue2));
    }

    public List<Module> getModules() {
        return modules;
    }

    public Module getModuleByMatricule(String matricule) {
        for (Module m : modules) {
            if (m.getMatricule().equalsIgnoreCase(matricule)) {
                return m;
            }
        }
        return null;
    }

    public boolean addModule(Module module) {
        return modules.add(module);
    }

    public boolean deleteModule(String matricule) {
        Iterator<Module> iterator = modules.iterator();
        while (iterator.hasNext()) {
            Module m = iterator.next();
            if (m.getMatricule().equalsIgnoreCase(matricule)) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }


    public boolean updateModule(String matricule, Module module) {
        for (int i = 0; i < modules.size(); i++) {
            Module m = modules.get(i);
            if (m.getMatricule().equalsIgnoreCase(matricule)) {
                module.setMatricule(matricule); // Keep same matricule
                modules.set(i, module);
                return true;
            }
        }
        return false;
    }
}
