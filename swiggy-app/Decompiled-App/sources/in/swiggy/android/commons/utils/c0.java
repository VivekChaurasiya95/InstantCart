package in.swiggy.android.commons.utils;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.util.Base64;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Regex f31945a = new Regex("data:image/.*;base64,");

    public static void a(File file, String str) {
        File fileD = d(file);
        if (fileD.exists()) {
            fileD.delete();
        }
        File file2 = new File(str);
        File fileD2 = d(file);
        try {
            FileInputStream fileInputStream = new FileInputStream(file2);
            FileOutputStream fileOutputStream = new FileOutputStream(fileD2);
            byte[] bArr = new byte[1024];
            while (true) {
                int i2 = fileInputStream.read(bArr);
                if (i2 <= 0) {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    fileInputStream.close();
                    return;
                }
                fileOutputStream.write(bArr, 0, i2);
            }
        } catch (Exception e2) {
            w.l("SharePlugin", e2);
            throw e2;
        }
    }

    public static Intent b(Uri uri, String str, String str2) {
        uri.getClass();
        Intent intentCreateChooser = Intent.createChooser(c(uri, str), str2);
        intentCreateChooser.getClass();
        return intentCreateChooser;
    }

    public static Intent c(Uri uri, String str) {
        uri.getClass();
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.STREAM", uri);
        intent.setType("image/png");
        intent.addFlags(1);
        intent.putExtra("android.intent.extra.TEXT", str == null ? "" : str);
        intent.setClipData(new ClipData(str, new String[]{"image/png"}, new ClipData.Item(uri)));
        return intent;
    }

    public static File d(File file) {
        File file2 = new File(file, "shareable");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        return new File(file2, "image.png");
    }

    public static void e(File file, String str) throws Exception {
        str.getClass();
        File fileD = d(file);
        if (fileD.exists()) {
            fileD.delete();
        }
        String strReplace = f31945a.replace(str, "");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(d(file));
            byte[] bArrDecode = Base64.decode(strReplace, 0);
            bArrDecode.getClass();
            fileOutputStream.write(bArrDecode);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e2) {
            w.l("SharePlugin", e2);
            throw e2;
        }
    }
}
