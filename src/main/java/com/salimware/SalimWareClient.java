package com.salimware;

import net.fabricmc.api.ClientModInitializer;

public class SalimWareClient implements ClientModInitializer {

public static final String MOD_ID = "salimware";

@Override
public void onInitializeClient() {
    System.out.println("[SalimWare] Client initialized successfully!");
}

}
