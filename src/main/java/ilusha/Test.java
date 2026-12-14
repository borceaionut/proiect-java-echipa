package ilusha;

import com.google.gson.Gson;
import ilusha.JSON.EquipmentJsonData;
import ilusha.UI.MainMenu;
import model.EchipamentSportiv;

import javax.swing.*;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class Test {

    private static final String EQUIPMENT_JSON_FILE = "/ilusha-equipment.json";

    public static void main(String[] args) throws IOException {
        List<EchipamentSportiv> esList = new ArrayList<>();
        List<Role> roleList = new ArrayList<>();
        List<PatineGheata> patineGheataList = new ArrayList<>();

        EquipmentJsonData equipmentData = readEquipmentJsonData();
        EquipmentJsonData.populateFromJson(equipmentData, esList, roleList, patineGheataList);

        SwingUtilities.invokeLater(() -> new MainMenu(esList, roleList, patineGheataList).setVisible(true));
    }


    public static EquipmentJsonData readEquipmentJsonData() throws IOException {
        InputStream inputStream = Test.class.getResourceAsStream(EQUIPMENT_JSON_FILE);

        if (inputStream == null) {
            throw new IllegalStateException("Could not find " + EQUIPMENT_JSON_FILE);
        }

        try (Reader reader = new InputStreamReader(inputStream, StandardCharsets.UTF_8)) {
            return new Gson().fromJson(reader, EquipmentJsonData.class);
        }
    }
}