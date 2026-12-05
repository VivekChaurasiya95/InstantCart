package com.fingerprintjs.android.fingerprint.device_id_providers;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.Settings;
import com.facebook.appevents.codeless.i;
import kotlin.Result;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ContentResolver f16429a;

    public /* synthetic */ a(ContentResolver contentResolver) {
        this.f16429a = contentResolver;
    }

    public String a() {
        Object objG = i.G(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.device_id_providers.AndroidIdProvider$getAndroidId$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ContentResolver contentResolver = this.b.f16429a;
                contentResolver.getClass();
                String string = Settings.Secure.getString(contentResolver, "android_id");
                string.getClass();
                return string;
            }
        });
        if (objG instanceof Result.Failure) {
            objG = "";
        }
        return (String) objG;
    }

    public String b() {
        Object objG = i.G(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.device_id_providers.GsfIdProvider$getGsfAndroidId$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                a aVar = this.b;
                Uri uri = Uri.parse("content://com.google.android.gsf.gservices");
                String[] strArr = {"android_id"};
                String str = null;
                try {
                    ContentResolver contentResolver = aVar.f16429a;
                    contentResolver.getClass();
                    Cursor cursorQuery = contentResolver.query(uri, null, null, strArr, null);
                    if (cursorQuery == null) {
                        return null;
                    }
                    if (!cursorQuery.moveToFirst() || cursorQuery.getColumnCount() < 2) {
                        cursorQuery.close();
                    } else {
                        try {
                            String string = cursorQuery.getString(1);
                            string.getClass();
                            String hexString = Long.toHexString(Long.parseLong(string));
                            cursorQuery.close();
                            str = hexString;
                        } catch (NumberFormatException unused) {
                            cursorQuery.close();
                        }
                    }
                } catch (Exception unused2) {
                }
                return str;
            }
        });
        if (objG instanceof Result.Failure) {
            objG = "";
        }
        return (String) objG;
    }
}
