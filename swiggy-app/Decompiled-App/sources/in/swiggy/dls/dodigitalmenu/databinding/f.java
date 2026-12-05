package in.swiggy.dls.dodigitalmenu.databinding;

import androidx.databinding.ObservableField;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements androidx.databinding.i, kotlinx.datetime.internal.format.parser.e, org.jsoup.select.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f83356a;

    public f(Collection collection) {
        collection.getClass();
        this.f83356a = LazyKt.lazy(new in.swiggy.android.widget_item_textbanner.c(collection, 21));
    }

    public static Set g(String str) {
        ArrayList arrayListA = in.swiggy.localsearch.extensions.a.a(str);
        ArrayList arrayList = new ArrayList(b0.q(arrayListA, 10));
        Iterator it = arrayListA.iterator();
        while (it.hasNext()) {
            String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            arrayList.add(lowerCase);
        }
        return CollectionsKt.I0(arrayList);
    }

    @Override // org.jsoup.select.n
    public void a(org.jsoup.nodes.n nVar, int i2) {
        StringBuilder sb = (StringBuilder) this.f83356a;
        if ((nVar instanceof org.jsoup.nodes.i) && ((org.jsoup.nodes.i) nVar).f90281c.f90324c && (nVar.o() instanceof org.jsoup.nodes.p) && !org.jsoup.nodes.p.B(sb)) {
            sb.append(SafeJsonPrimitive.NULL_CHAR);
        }
    }

    @Override // androidx.databinding.i
    public void b() {
        ObservableField observableField;
        g gVar = (g) this.f83356a;
        String strS = com.bumptech.glide.d.S(gVar.y);
        in.swiggy.android.dodigitalmenu.viewmodel.r rVar = gVar.D;
        if (rVar == null || (observableField = rVar.f46486l) == null) {
            return;
        }
        observableField.f(strS);
    }

    @Override // org.jsoup.select.n
    public void c(org.jsoup.nodes.n nVar, int i2) {
        StringBuilder sb = (StringBuilder) this.f83356a;
        if (nVar instanceof org.jsoup.nodes.p) {
            org.jsoup.nodes.i.A(sb, (org.jsoup.nodes.p) nVar);
            return;
        }
        if (nVar instanceof org.jsoup.nodes.i) {
            org.jsoup.nodes.i iVar = (org.jsoup.nodes.i) nVar;
            if (sb.length() > 0) {
                org.jsoup.parser.g gVar = iVar.f90281c;
                if ((gVar.f90324c || gVar.f90323a.equals("br")) && !org.jsoup.nodes.p.B(sb)) {
                    sb.append(SafeJsonPrimitive.NULL_CHAR);
                }
            }
        }
    }

    @Override // kotlinx.datetime.internal.format.parser.e
    public String d() {
        return androidx.camera.camera2.internal.l.s(new StringBuilder("attempted to overwrite the existing value '"), this.f83356a, '\'');
    }

    public void e(org.bouncycastle.util.c cVar) {
        try {
            ((ByteArrayOutputStream) this.f83356a).write(cVar.getEncoded());
        } catch (Exception e2) {
            retrofit2.b.c(e2.getMessage(), e2);
        }
    }

    public void f(byte[] bArr) {
        try {
            ((ByteArrayOutputStream) this.f83356a).write(bArr);
        } catch (Exception e2) {
            retrofit2.b.c(e2.getMessage(), e2);
        }
    }

    public void h(int i2) {
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.f83356a;
        byteArrayOutputStream.write((byte) (i2 >>> 24));
        byteArrayOutputStream.write((byte) (i2 >>> 16));
        byteArrayOutputStream.write((byte) (i2 >>> 8));
        byteArrayOutputStream.write((byte) i2);
    }

    public /* synthetic */ f(Object obj) {
        this.f83356a = obj;
    }

    public f() {
        this.f83356a = new ByteArrayOutputStream();
    }

    public f(in.swiggy.android.track.viewmodels.v3.directions.a aVar, in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar2) {
        this.f83356a = aVar;
    }
}
