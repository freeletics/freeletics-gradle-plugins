package com.freeletics.gradle.scripts

import com.google.api.client.http.javanet.NetHttpTransport
import com.google.api.client.json.gson.GsonFactory
import com.google.api.services.sheets.v4.Sheets
import com.google.api.services.sheets.v4.SheetsScopes.SPREADSHEETS_READONLY
import com.google.auth.http.HttpCredentialsAdapter
import com.google.auth.oauth2.GoogleCredentials
import java.io.ByteArrayInputStream

public class GoogleSheetsReader(applicationName: String, credentials: GoogleCredentials) {
    public constructor(
        applicationName: String,
        jsonKey: String,
    ) : this(applicationName, GoogleCredentials.fromStream(ByteArrayInputStream(jsonKey.toByteArray())))

    private val sheets = Sheets.Builder(
        NetHttpTransport(),
        GsonFactory.getDefaultInstance(),
        HttpCredentialsAdapter(credentials.createScoped(listOf(SPREADSHEETS_READONLY))),
    ).setApplicationName(applicationName).build()

    public fun read(spreadsheetId: String, range: String): List<List<Any>> {
        return sheets.spreadsheets()
            .values()
            .get(spreadsheetId, range)
            .execute()!!
            .getValues()
    }
}
