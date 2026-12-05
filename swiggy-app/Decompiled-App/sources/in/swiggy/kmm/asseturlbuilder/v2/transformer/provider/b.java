package in.swiggy.kmm.asseturlbuilder.v2.transformer.provider;

import androidx.work.impl.model.p;
import in.swiggy.android.notificationkit.utils.j;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.Segment;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.x;
import kotlin.collections.z;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class b {
    public static final Set b = x.U(new String[]{"mp4", "webm", "mov", "avi", "mkv"});

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.kmm.asseturlbuilder.v2.transformer.config.b f84755a;

    public b(in.swiggy.kmm.asseturlbuilder.v2.transformer.config.b bVar) {
        this.f84755a = bVar;
    }

    public final void a(j jVar, String str) {
        jVar.d("swiggy");
        jVar.d(str);
        jVar.d("upload");
    }

    public final String b(Segment segment, String str, String str2) {
        String strD = d(segment);
        j jVar = new j();
        jVar.b = "https";
        jVar.f(strD);
        a(jVar, str);
        jVar.b(str2);
        return jVar.h().b();
    }

    public final String c(String str, Segment segment, c cVar) {
        String str2;
        segment.getClass();
        if (StringsKt.T(str)) {
            return "";
        }
        if (kotlin.text.x.p(StringsKt.n0(str, '?'), ".svg", false)) {
            return b(segment, CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, str);
        }
        ListBuilder listBuilderB = z.b();
        int i2 = a.f84754a[cVar.f84759e.ordinal()];
        if (i2 == 1) {
            str2 = "c_fill";
        } else if (i2 == 2) {
            str2 = "c_fit";
        } else {
            if (i2 != 3) {
                p.j();
                return null;
            }
            str2 = "c_crop";
        }
        listBuilderB.add(str2);
        listBuilderB.add("fl_lossy");
        listBuilderB.add(cVar.f84757c.getParam());
        listBuilderB.add(cVar.f84758d.getParam());
        int i3 = cVar.b;
        if (i3 > 0) {
            listBuilderB.add("h_" + i3);
        }
        int i4 = cVar.f84756a;
        if (i4 > 0) {
            listBuilderB.add("w_" + i4);
        }
        if (cVar.f84760f) {
            listBuilderB.add("e_grayscale");
        }
        String strB0 = CollectionsKt.b0(z.a(listBuilderB), ",", null, null, null, 62);
        String strD = d(segment);
        j jVar = new j();
        jVar.b = "https";
        jVar.f(strD);
        a(jVar, CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE);
        if (strB0.length() > 0) {
            jVar.b(strB0);
        }
        jVar.b(str);
        return jVar.h().b();
    }

    public final String d(Segment segment) {
        segment.getClass();
        String str = (String) this.f84755a.f84738l.get(segment);
        if (str != null) {
            return str;
        }
        String defaultPrefix = segment.getDefaultPrefix();
        return StringsKt.T(defaultPrefix) ? "media-assets.swiggy.com" : defaultPrefix.concat("-media-assets.swiggy.com");
    }
}
