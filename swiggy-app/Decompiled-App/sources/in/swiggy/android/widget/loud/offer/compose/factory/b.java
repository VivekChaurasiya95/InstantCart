package in.swiggy.android.widget.loud.offer.compose.factory;

import android.content.SharedPreferences;
import com.facebook.appevents.j;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.f2;
import in.swiggy.android.widget.compose.kit.m;
import in.swiggy.android.widget.compose.kit.p;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.x0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f74826a;
    public final b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f74827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f74828d;

    public b(in.swiggy.android.analytics.interfaces.a aVar, b2 b2Var, k kVar, SharedPreferences sharedPreferences) {
        aVar.getClass();
        b2Var.getClass();
        kVar.getClass();
        sharedPreferences.getClass();
        this.f74826a = aVar;
        this.b = b2Var;
        this.f74827c = kVar;
        this.f74828d = j.U(3600L, sharedPreferences.getString("start_expiry_time_slot", "3600"));
    }

    @Override // in.swiggy.android.widget.compose.kit.p
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.menu.offer.model.a.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.p
    public final List b(GridWidgetItem gridWidgetItem, GridLayout gridLayout, m mVar) {
        gridWidgetItem.getClass();
        gridLayout.getClass();
        in.swiggy.android.tejas.feature.menu.offer.model.a aVar = gridWidgetItem instanceof in.swiggy.android.tejas.feature.menu.offer.model.a ? (in.swiggy.android.tejas.feature.menu.offer.model.a) gridWidgetItem : null;
        if (aVar == null) {
            return null;
        }
        List info = aVar.getInfo();
        ArrayList arrayList = new ArrayList(b0.q(info, 10));
        int i2 = 0;
        for (Object obj : info) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            arrayList.add(new a((in.swiggy.android.tejas.feature.menu.offer.model.c) obj, new in.swiggy.android.widget.compose.kit.q(mVar, i2), this.f74826a, this.b, this.f74827c, this.f74828d, aVar.getInfo().size(), new f2(1.0f), new e2(84.0f)));
            i2 = i3;
        }
        return arrayList;
    }
}
