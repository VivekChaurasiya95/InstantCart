package defpackage;

import android.os.Build;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import kotlin.Pair;

/* JADX INFO: loaded from: classes3.dex */
public final class g1 {
    public static Pair a() {
        Pair pair = new Pair(Deobfuscator$devicefingerprint$Release.getString(-37071713326467L), Deobfuscator$devicefingerprint$Release.getString(-37076008293763L));
        try {
            String property = System.getProperty(Deobfuscator$devicefingerprint$Release.getString(-37080303261059L));
            if (property == null) {
                property = Deobfuscator$devicefingerprint$Release.getString(-37114662999427L);
            } else {
                Deobfuscator$devicefingerprint$Release.getString(-37149022737795L);
            }
            String string = Deobfuscator$devicefingerprint$Release.getString(-37333706331523L);
            string.getClass();
            String str = "";
            try {
                Process processExec = Runtime.getRuntime().exec(string);
                processExec.getClass();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                String line = bufferedReader.readLine();
                bufferedReader.close();
                line.getClass();
                str = line;
            } catch (Throwable th) {
                ExceptionSafeExecutorKt.logError(th);
            }
            return new Pair(property, str);
        } catch (Throwable th2) {
            ExceptionSafeExecutorKt.logError(th2);
            return pair;
        }
    }

    public static String b() {
        String string = Deobfuscator$devicefingerprint$Release.getString(-37063123391875L);
        try {
            return Build.ID.toString();
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return string;
        }
    }

    public static String c() {
        String string = Deobfuscator$devicefingerprint$Release.getString(-37067418359171L);
        try {
            return String.valueOf(Build.TIME);
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return string;
        }
    }
}
