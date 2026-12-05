package in.swiggy.android.widget.unserviceable.restaurant.compose.factory;

import android.app.Application;
import android.content.SharedPreferences;
import androidx.camera.camera2.internal.l;
import androidx.compose.material.z;
import in.swiggy.android.commonapp.search.compose.result.filters.i;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.listingkit.interfaces.x;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.restaurant.card.compose.r1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.x0;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f78961a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f78962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x f78963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f78964e;

    public b(in.swiggy.android.analytics.interfaces.a aVar, c cVar, k kVar, x xVar, Application application, SharedPreferences sharedPreferences) {
        aVar.getClass();
        cVar.getClass();
        kVar.getClass();
        xVar.getClass();
        application.getClass();
        sharedPreferences.getClass();
        this.f78961a = aVar;
        this.b = cVar;
        this.f78962c = kVar;
        this.f78963d = xVar;
        this.f78964e = new in.swiggy.android.dls.imageloading.a(new i(9), in.swiggy.android.commonsui.utils.dls.i.b(new in.swiggy.android.commonsui.utils.dls.i(sharedPreferences, application, cVar), null, null, 3));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        listingCardEntity.getClass();
        in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a aVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a ? (in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a) listingCardEntity : null;
        if (aVar != null) {
            return e(aVar, hVar, null);
        }
        return null;
    }

    public final h0 e(in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a aVar, h hVar, Map map) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        r1 r1Var = new r1(3, ref$BooleanRef, hVar, this);
        int iN = this.f78962c.n(g.dimen_44dp);
        List images = aVar.a().getImages();
        String str = hVar.f69883h;
        BusinessLine businessLine = hVar.f69886k;
        List listW0 = CollectionsKt.w0(images, 3);
        ArrayList arrayList = new ArrayList(b0.q(listW0, 10));
        Iterator it = listW0.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                kotlinx.collections.immutable.implementations.immutableList.a aVarL0 = org.slf4j.helpers.g.l0(arrayList);
                LabelEntity title = aVar.a().getTitle();
                in.swiggy.android.widget.label.compose.f fVarR = title != null ? in.swiggy.android.dodineoutwidgets.di.a.R(title, l.o(hVar.f69883h, ":title"), hVar.f69886k) : null;
                CTA cta = aVar.a().getCta();
                in.swiggy.android.widget.unserviceable.restaurant.compose.c cVar = new in.swiggy.android.widget.unserviceable.restaurant.compose.c(str, businessLine, aVarL0, fVarR, cta != null ? cta.getText() : null, this.f78964e);
                a aVar2 = new a(this, aVar, hVar);
                return new h0(kotlinx.coroutines.flow.i.a(cVar), new z(r1Var, aVar2, this, aVar, map, hVar, 8), new in.swiggy.android.widget.menu.filter.badge.compose.b(20, r1Var, aVar2), null, null, hVar.f69883h, false, null, null, null, null, null, new in.swiggy.android.commonapp.search.compose.result.x(ref$BooleanRef, 2), null, null, null, 61400);
            }
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            String str2 = (String) next;
            boolean z = true;
            if (images.size() - 1 <= i2) {
                z = false;
            }
            arrayList.add(c.g(this.b, iN, iN, str2, z));
            i2 = i3;
        }
    }
}
