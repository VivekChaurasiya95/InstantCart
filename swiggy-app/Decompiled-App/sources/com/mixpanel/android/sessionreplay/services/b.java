package com.mixpanel.android.sessionreplay.services;

import android.app.Application;
import android.content.SharedPreferences;
import android.util.Base64;
import com.mixpanel.android.sessionreplay.logging.LogLevel;
import com.mixpanel.android.sessionreplay.network.RequestMethod;
import com.mixpanel.android.sessionreplay.network.c;
import com.mixpanel.android.sessionreplay.network.i;
import defpackage.e;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.k;
import kotlin.l;
import kotlin.text.Charsets;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.s;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r f23775c = s.a(new com.mixpanel.android.sessionreplay.models.a(3));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f23776a;
    public final c b;

    public b(Application application) {
        c cVar = new c();
        this.f23776a = application;
        this.b = cVar;
    }

    public final void a(String str) {
        try {
            SharedPreferences.Editor editorEdit = this.f23776a.getSharedPreferences("mp_session_replay_prefs", 0).edit();
            editorEdit.putBoolean("mp_sr_recording_" + str + "_enabled", false);
            editorEdit.putLong("mp_sr_recording_" + str + "_timestamp", System.currentTimeMillis());
            editorEdit.apply();
        } catch (Exception e2) {
            ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.ERROR, w.k("Failed to cache recording state: ", e2.getMessage()));
        }
    }

    public final boolean b(String str) {
        try {
            SharedPreferences sharedPreferences = this.f23776a.getSharedPreferences("mp_session_replay_prefs", 0);
            String str2 = "mp_sr_recording_" + str + "_enabled";
            if (!sharedPreferences.contains(str2)) {
                ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.INFO, "No cached recording state, defaulting to enabled");
                return true;
            }
            boolean z = sharedPreferences.getBoolean(str2, true);
            if (z) {
                return z;
            }
            ArrayList arrayList2 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.INFO, "Using cached recording state: disabled");
            return z;
        } catch (Exception e2) {
            ArrayList arrayList3 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.ERROR, w.k("Failed to check cached recording state: ", e2.getMessage()));
            return true;
        }
    }

    public final void c(String str) {
        try {
            SharedPreferences.Editor editorEdit = this.f23776a.getSharedPreferences("mp_session_replay_prefs", 0).edit();
            editorEdit.remove("mp_sr_recording_" + str + "_enabled");
            editorEdit.remove("mp_sr_recording_" + str + "_timestamp");
            editorEdit.apply();
        } catch (Exception e2) {
            ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.ERROR, w.k("Failed to clear recording cache: ", e2.getMessage()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, ContinuationImpl continuationImpl) throws Throwable {
        SettingsService$isRecordingEnabled$1 settingsService$isRecordingEnabled$1;
        boolean zB;
        if (continuationImpl instanceof SettingsService$isRecordingEnabled$1) {
            settingsService$isRecordingEnabled$1 = (SettingsService$isRecordingEnabled$1) continuationImpl;
            int i2 = settingsService$isRecordingEnabled$1.f23759e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                settingsService$isRecordingEnabled$1.f23759e = i2 - Integer.MIN_VALUE;
            } else {
                settingsService$isRecordingEnabled$1 = new SettingsService$isRecordingEnabled$1(this, continuationImpl);
            }
        } else {
            settingsService$isRecordingEnabled$1 = new SettingsService$isRecordingEnabled$1(this, continuationImpl);
        }
        Object objE = settingsService$isRecordingEnabled$1.f23757c;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = settingsService$isRecordingEnabled$1.f23759e;
        try {
            if (i3 == 0) {
                l.b(objE);
                settingsService$isRecordingEnabled$1.f23756a = this;
                settingsService$isRecordingEnabled$1.b = str;
                settingsService$isRecordingEnabled$1.f23759e = 1;
                objE = e(str, settingsService$isRecordingEnabled$1);
                if (objE == obj) {
                    return obj;
                }
            } else {
                if (i3 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = settingsService$isRecordingEnabled$1.b;
                b bVar = settingsService$isRecordingEnabled$1.f23756a;
                l.b(objE);
            }
            zB = ((Boolean) objE).booleanValue();
        } catch (Exception e2) {
            ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, w.k("Settings check failed: ", e2.getMessage()));
            zB = b(str);
        }
        return Boolean.valueOf(zB);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object e(String str, ContinuationImpl continuationImpl) throws Throwable {
        SettingsService$performSettingsCheck$1 settingsService$performSettingsCheck$1;
        b bVar;
        Object obj;
        String str2;
        String message;
        boolean zB;
        if (continuationImpl instanceof SettingsService$performSettingsCheck$1) {
            settingsService$performSettingsCheck$1 = (SettingsService$performSettingsCheck$1) continuationImpl;
            int i2 = settingsService$performSettingsCheck$1.f23763e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                settingsService$performSettingsCheck$1.f23763e = i2 - Integer.MIN_VALUE;
            } else {
                settingsService$performSettingsCheck$1 = new SettingsService$performSettingsCheck$1(this, continuationImpl);
            }
        } else {
            settingsService$performSettingsCheck$1 = new SettingsService$performSettingsCheck$1(this, continuationImpl);
        }
        Object obj2 = settingsService$performSettingsCheck$1.f23761c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = settingsService$performSettingsCheck$1.f23763e;
        if (i3 == 0) {
            l.b(obj2);
            ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.INFO, w.k("Checking recording settings for project: ", str));
            RequestMethod requestMethod = RequestMethod.GET;
            List listJ = a0.j(new Pair("recording", "1"), new Pair("mp_lib", "android-sr"), new Pair("$lib_version", "1.0.5"));
            byte[] bytes = androidx.camera.camera2.internal.l.o(str, ":").getBytes(Charsets.UTF_8);
            bytes.getClass();
            com.mixpanel.android.sessionreplay.network.a aVar = new com.mixpanel.android.sessionreplay.network.a("https://api.mixpanel.com/settings", requestMethod, null, listJ, androidx.compose.ui.unit.a.q("Authorization", w.k("Basic ", Base64.encodeToString(bytes, 2))), new Long(5000L));
            settingsService$performSettingsCheck$1.f23760a = this;
            settingsService$performSettingsCheck$1.b = str;
            settingsService$performSettingsCheck$1.f23763e = 1;
            Object objD = c.d(this.b, aVar, settingsService$performSettingsCheck$1);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
            bVar = this;
            obj = objD;
            str2 = str;
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str3 = settingsService$performSettingsCheck$1.b;
            bVar = settingsService$performSettingsCheck$1.f23760a;
            l.b(obj2);
            Object obj3 = ((Result) obj2).f87264a;
            str2 = str3;
            obj = obj3;
        }
        k kVar = Result.b;
        boolean z = obj instanceof Result.Failure;
        if (z) {
            Throwable thA = Result.a(obj);
            bVar.getClass();
            if (thA == null || (message = thA.getMessage()) == null) {
                message = "Unknown error";
            }
            ArrayList arrayList2 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, w.D("Settings API error: ", message, " -- checking cache..."));
            zB = bVar.b(str2);
        } else {
            String str4 = (String) (z ? null : obj);
            if (str4 == null) {
                str4 = "";
            }
            bVar.getClass();
            try {
                ArrayList arrayList3 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                String strConcat = "Parsing settings response: ".concat(str4);
                LogLevel logLevel = LogLevel.DEBUG;
                com.mixpanel.android.sessionreplay.logging.a.a(logLevel, strConcat);
                r rVar = f23775c;
                rVar.getClass();
                i iVar = (i) rVar.b(str4, i.Companion.serializer());
                zB = iVar.f23727a.f23725a;
                com.mixpanel.android.sessionreplay.logging.a.a(logLevel, "Recording is_enabled value: " + zB);
                if (zB) {
                    com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.INFO, "Recording settings check complete: enabled");
                    bVar.c(str2);
                } else {
                    LogLevel logLevel2 = LogLevel.WARNING;
                    com.mixpanel.android.sessionreplay.logging.a.a(logLevel2, "Recording settings check complete: disabled");
                    String str5 = iVar.f23727a.b;
                    if (str5 != null) {
                        com.mixpanel.android.sessionreplay.logging.a.a(logLevel2, "Recording settings error message: ".concat(str5));
                    }
                    bVar.a(str2);
                }
            } catch (Exception e2) {
                ArrayList arrayList4 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.ERROR, w.k("Failed to parse settings response: ", e2.getMessage()));
                zB = bVar.b(str2);
            }
        }
        return Boolean.valueOf(zB);
    }
}
