package in.swiggy.android.feature.diagnostics.filestorage.items;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.base.h;
import java.io.File;
import java.text.NumberFormat;
import kotlin.Lazy;
import kotlin.LazyKt;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public class a extends h {
    public final int v;
    public final String w;
    public final long y;
    public final Lazy x = LazyKt.lazy(new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(this, 19));
    public final String z = h4();

    public a(int i2, File file) {
        this.v = i2;
        this.w = file.getName();
        this.y = file.length();
    }

    public final String h4() {
        StringBuilder sb = new StringBuilder();
        int i2 = this.v;
        if (i2 >= 0) {
            int i3 = 0;
            while (true) {
                sb.append(" ");
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        }
        sb.append(this.w + " - " + k4());
        sb.append("\n");
        return sb.toString();
    }

    public String i4() {
        return this.z;
    }

    public long j4() {
        return this.y;
    }

    public final String k4() {
        return l.o(NumberFormat.getInstance().format(j4() / FileUtils.ONE_KB), " KB");
    }
}
