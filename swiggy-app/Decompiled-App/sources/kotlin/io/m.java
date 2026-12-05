package kotlin.io;

import java.io.File;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public class m extends l {
    public static boolean d(File file) {
        file.getClass();
        FileWalkDirection fileWalkDirection = FileWalkDirection.BOTTOM_UP;
        fileWalkDirection.getClass();
        g gVar = new g(new i(file, fileWalkDirection, null, null, null, 0, 32, null));
        while (true) {
            boolean z = true;
            while (gVar.hasNext()) {
                File file2 = (File) gVar.next();
                if (file2.delete() || !file2.exists()) {
                    if (z) {
                    }
                }
                z = false;
            }
            return z;
        }
    }

    public static File e(File file) {
        int length;
        int iQ;
        File file2 = new File("image_cache");
        String path = file2.getPath();
        path.getClass();
        char c2 = File.separatorChar;
        int iQ2 = StringsKt.Q(path, c2, 0, 4);
        if (iQ2 == 0) {
            if (path.length() <= 1 || path.charAt(1) != c2 || (iQ = StringsKt.Q(path, c2, 2, 4)) < 0) {
                length = 1;
            } else {
                int iQ3 = StringsKt.Q(path, c2, iQ + 1, 4);
                length = iQ3 >= 0 ? iQ3 + 1 : path.length();
            }
        } else if (iQ2 <= 0 || path.charAt(iQ2 - 1) != ':') {
            length = (iQ2 == -1 && StringsKt.N(path, ':')) ? path.length() : 0;
        } else {
            length = iQ2 + 1;
        }
        if (length > 0) {
            return file2;
        }
        String string = file.toString();
        string.getClass();
        if ((string.length() == 0) || StringsKt.N(string, c2)) {
            return new File(string + file2);
        }
        return new File(string + c2 + file2);
    }
}
