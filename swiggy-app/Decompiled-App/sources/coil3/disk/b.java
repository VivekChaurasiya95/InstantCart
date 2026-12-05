package coil3.disk;

import androidx.compose.foundation.lazy.layout.r1;
import com.newrelic.agent.android.payload.AbstractFileStore;
import java.io.IOException;
import java.util.ArrayList;
import okio.e0;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13565a;
    public final long[] b = new long[2];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f13566c = new ArrayList(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f13567d = new ArrayList(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public r1 f13570g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13571h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e f13572i;

    public b(e eVar, String str) {
        this.f13572i = eVar;
        this.f13565a = str;
        StringBuilder sb = new StringBuilder(str);
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        int length = sb.length();
        for (int i2 = 0; i2 < 2; i2++) {
            sb.append(i2);
            this.f13566c.add(this.f13572i.f13575a.e(sb.toString()));
            sb.append(AbstractFileStore.TMP_SUFFIX);
            this.f13567d.add(this.f13572i.f13575a.e(sb.toString()));
            sb.setLength(length);
        }
    }

    public final c a() {
        if (!this.f13568e || this.f13570g != null || this.f13569f) {
            return null;
        }
        ArrayList arrayList = this.f13566c;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            e eVar = this.f13572i;
            if (i2 >= size) {
                this.f13571h++;
                return new c(eVar, this);
            }
            if (!eVar.q.exists((e0) arrayList.get(i2))) {
                try {
                    eVar.v(this);
                } catch (IOException unused) {
                }
                return null;
            }
            i2++;
        }
    }
}
