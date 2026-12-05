package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.camera.camera2.internal.l;
import androidx.compose.ui.graphics.b;
import com.facebook.appevents.c;
import com.google.firebase.sessions.settings.RemoteSettings;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.UUID;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes4.dex */
public final class x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f91175a;

    public final String a() throws IOException {
        Context context = this.f91175a;
        if (b.a(context, Deobfuscator$devicefingerprint$Release.getString(-32231285183875L)) != 0 || b.a(context, Deobfuscator$devicefingerprint$Release.getString(-32411673810307L)) != 0) {
            return Deobfuscator$devicefingerprint$Release.getString(-33940682167683L);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 30) {
            File file = new File(Deobfuscator$devicefingerprint$Release.getString(-33558430078339L), Deobfuscator$devicefingerprint$Release.getString(-33511185438083L));
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, Deobfuscator$devicefingerprint$Release.getString(-33588494849411L));
            if (file2.exists()) {
                byte[] bArr = new byte[(int) file2.length()];
                FileInputStream fileInputStream = new FileInputStream(file2);
                try {
                    fileInputStream.read(bArr);
                    fileInputStream.close();
                    return new String(bArr, Charsets.UTF_8);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        c.j(fileInputStream, th);
                        throw th2;
                    }
                }
            }
            if (i2 >= 29 && !Environment.isExternalStorageLegacy()) {
                return Deobfuscator$devicefingerprint$Release.getString(-33644329424259L);
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                String string = UUID.randomUUID().toString();
                Deobfuscator$devicefingerprint$Release.getString(-33648624391555L);
                string.getClass();
                byte[] bytes = string.getBytes(Charsets.UTF_8);
                Deobfuscator$devicefingerprint$Release.getString(-33751703606659L);
                bytes.getClass();
                fileOutputStream.write(bytes);
                fileOutputStream.close();
                return string;
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    c.j(fileOutputStream, th3);
                    throw th4;
                }
            }
        }
        if (b.a(context, Deobfuscator$devicefingerprint$Release.getString(-32587767469443L)) != 0) {
            return Deobfuscator$devicefingerprint$Release.getString(-33506890470787L);
        }
        ContentResolver contentResolver = context.getContentResolver();
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Deobfuscator$devicefingerprint$Release.getString(-32772451063171L));
        File file3 = new File(l.p(externalStoragePublicDirectory != null ? externalStoragePublicDirectory.getPath() : null, RemoteSettings.FORWARD_SLASH_STRING, Environment.DIRECTORY_DOCUMENTS, "/PrismFiles/prism_Id.txt"));
        if (file3.exists()) {
            File externalStoragePublicDirectory2 = Environment.getExternalStoragePublicDirectory(Deobfuscator$devicefingerprint$Release.getString(-33502595503491L));
            Uri uriFromFile = Uri.fromFile(new File(l.p(externalStoragePublicDirectory2 != null ? externalStoragePublicDirectory2.getPath() : null, RemoteSettings.FORWARD_SLASH_STRING, Environment.DIRECTORY_DOCUMENTS, "/PrismFiles/prism_Id.txt")));
            byte[] bArr2 = new byte[(int) file3.length()];
            OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriFromFile);
            if (outputStreamOpenOutputStream != null) {
                try {
                    outputStreamOpenOutputStream.write(bArr2);
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        c.j(outputStreamOpenOutputStream, th5);
                        throw th6;
                    }
                }
            }
            c.j(outputStreamOpenOutputStream, null);
            return new String(bArr2, Charsets.UTF_8);
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(Deobfuscator$devicefingerprint$Release.getString(-32776746030467L), Deobfuscator$devicefingerprint$Release.getString(-32836875572611L));
        contentValues.put(Deobfuscator$devicefingerprint$Release.getString(-32892710147459L), Deobfuscator$devicefingerprint$Release.getString(-32935659820419L));
        contentValues.put(Deobfuscator$devicefingerprint$Release.getString(-32982904460675L), (Integer) 1);
        contentValues.put(Deobfuscator$devicefingerprint$Release.getString(-33030149100931L), Environment.DIRECTORY_DOCUMENTS + "/PrismFiles");
        Uri uriInsert = contentResolver.insert(MediaStore.Files.getContentUri(Deobfuscator$devicefingerprint$Release.getString(-33090278643075L)), contentValues);
        OutputStream outputStreamOpenOutputStream2 = uriInsert != null ? contentResolver.openOutputStream(uriInsert) : null;
        String string2 = UUID.randomUUID().toString();
        Deobfuscator$devicefingerprint$Release.getString(-33163293087107L);
        string2.getClass();
        if (outputStreamOpenOutputStream2 != null) {
            byte[] bytes2 = string2.getBytes(Charsets.UTF_8);
            Deobfuscator$devicefingerprint$Release.getString(-33266372302211L);
            bytes2.getClass();
            outputStreamOpenOutputStream2.write(bytes2);
        }
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put(Deobfuscator$devicefingerprint$Release.getString(-33455350863235L), (Integer) 0);
        if (uriInsert != null) {
            contentResolver.update(uriInsert, contentValues2, null, null);
        }
        return string2;
    }
}
