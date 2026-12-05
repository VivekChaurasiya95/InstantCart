package defpackage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;

/* JADX INFO: loaded from: classes3.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ContentResolver f27442a;

    public f1(ContentResolver contentResolver) {
        Deobfuscator$devicefingerprint$Release.getString(-45614403278211L);
        contentResolver.getClass();
        this.f27442a = contentResolver;
    }

    public static final String a(f1 f1Var) {
        f1Var.getClass();
        Uri uri = Uri.parse(Deobfuscator$devicefingerprint$Release.getString(-45687417722243L));
        Deobfuscator$devicefingerprint$Release.getString(-45872101315971L);
        uri.getClass();
        Cursor cursorQuery = f1Var.f27442a.query(uri, null, null, new String[]{Deobfuscator$devicefingerprint$Release.getString(-45923640923523L)}, null);
        if (cursorQuery != null) {
            if (!cursorQuery.moveToFirst() || cursorQuery.getColumnCount() < 2) {
                cursorQuery.close();
                return null;
            }
            try {
                String string = cursorQuery.getString(1);
                if (string != null && string.length() != 0) {
                    Deobfuscator$devicefingerprint$Release.getString(-45970885563779L);
                    string.getClass();
                    String hexString = Long.toHexString(Long.parseLong(string));
                    cursorQuery.close();
                    return hexString;
                }
                cursorQuery.close();
            } catch (Throwable th) {
                ExceptionSafeExecutorKt.logError(th);
                cursorQuery.close();
                return null;
            }
        }
        return null;
    }
}
