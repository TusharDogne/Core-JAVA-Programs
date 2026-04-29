Java code of multiple pairing bluetoth devices …


import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.os.Bundle;
import android.util.Log;

import java.io.IOException;
import java.util.Set;
import java.util.UUID;

public class MainActivity extends AppCompatActivity {

    private BluetoothAdapter bluetoothAdapter;
    private BluetoothSocket[] bluetoothSockets = new BluetoothSocket[3];
    private static final UUID uuid = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB"); // UUID for Bluetooth Serial Port Profile (SPP)

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();

        // Check if Bluetooth is supported on the device
        if (bluetoothAdapter == null) {
            Log.e("Bluetooth", "Bluetooth is not supported on this device");
            return;
        }

        // Check if Bluetooth is enabled on the device
        if (!bluetoothAdapter.isEnabled()) {
            Log.e("Bluetooth", "Bluetooth is not enabled on this device");
            return;
        }

        // Get a list of paired Bluetooth devices
        Set<BluetoothDevice> pairedDevices = bluetoothAdapter.getBondedDevices();

        // Check if there are at least three paired Bluetooth devices
        if (pairedDevices.size() < 3) {
            Log.e("Bluetooth", "There are less than three paired Bluetooth devices on this device");
            return;
        }

        // Connect to each Bluetooth device and save the BluetoothSocket
        int i = 0;
        for (BluetoothDevice device : pairedDevices) {
            if (i >= 3) {
                break; // Stop after connecting to three devices
            }
            try {
                bluetoothSockets[i] = device.createInsecureRfcommSocketToServiceRecord(uuid);
                bluetoothSockets[i].connect();
                i++;
            } catch (IOException e) {
                Log.e("Bluetooth", "Error connecting to Bluetooth device " + device.getName() + ": " + e.getMessage());
            }
        }
    }
}
- [ ]