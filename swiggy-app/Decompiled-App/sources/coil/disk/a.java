package coil.disk;

import androidx.compose.foundation.lazy.layout.r1;
import com.newrelic.agent.android.payload.AbstractFileStore;
import java.io.IOException;
import java.util.ArrayList;
import okio.e0;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13146a;
    public final long[] b = new long[2];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f13147c = new ArrayList(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f13148d = new ArrayList(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13149e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13150f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public r1 f13151g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13152h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d f13153i;

    public a(d dVar, String str) {
        this.f13153i = dVar;
        this.f13146a = str;
        StringBuilder sb = new StringBuilder(str);
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        int length = sb.length();
        for (int i2 = 0; i2 < 2; i2++) {
            sb.append(i2);
            this.f13147c.add(this.f13153i.f13156a.e(sb.toString()));
            sb.append(AbstractFileStore.TMP_SUFFIX);
            this.f13148d.add(this.f13153i.f13156a.e(sb.toString()));
            sb.setLength(length);
        }
    }

    public final b a() {
        if (!this.f13149e || this.f13151g != null || this.f13150f) {
            return null;
        }
        ArrayList arrayList = this.f13147c;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            d dVar = this.f13153i;
            if (i2 >= size) {
                this.f13152h++;
                return new b(dVar, this);
            }
            int i3 = i2 + 1;
            if (!dVar.p.exists((e0) arrayList.get(i2))) {
                try {
                    dVar.v(this);
                } catch (IOException unused) {
                }
                return null;
            }
            i2 = i3;
        }
    }
}
