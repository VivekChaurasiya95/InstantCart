package in.swiggy.android.widget.discovery.facets.compose.factory;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.widget.compose.kit.q0;
import in.swiggy.android.widget.discovery.facets.compose.kit.l;
import in.swiggy.android.widget.menu.filter.badge.compose.kit.k;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.o0;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70592a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f70593c;

    public h(j jVar, i iVar, int i2) {
        this.f70592a = i2;
        switch (i2) {
            case 1:
                jVar.getClass();
                iVar.getClass();
                this.b = jVar;
                this.f70593c = iVar;
                break;
            default:
                jVar.getClass();
                iVar.getClass();
                this.b = jVar;
                this.f70593c = iVar;
                break;
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.q0
    public final Map b() {
        int i2 = this.f70592a;
        i iVar = this.f70593c;
        switch (i2) {
            case 0:
                return o0.b(new Pair(l.class, new in.swiggy.android.widget.discovery.facets.compose.b(new in.swiggy.android.dls.imageloading.a(j.b(this.b, false, null, null, false, false, 511), i.b(iVar, BucketKey$BucketKeyValue.PASSIVE, null, 2)), 0)));
            default:
                return o0.b(new Pair(k.class, new in.swiggy.android.widget.discovery.facets.compose.b(new in.swiggy.android.dls.imageloading.a(j.b(this.b, false, null, null, false, false, 511), i.b(iVar, BucketKey$BucketKeyValue.AGGRESSIVE, null, 2)), 1)));
        }
    }
}
