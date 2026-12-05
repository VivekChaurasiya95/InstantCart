package androidx.compose.foundation.text.selection;

import in.swiggy.android.instamart.discovery.landing.compose.screen.t1;
import in.swiggy.android.repositories.cart.services.MroCartContext;
import in.swiggy.android.repositories.cart.services.MroCartService;
import in.swiggy.android.repositories.cart.services.MroRetainedState;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5117a = 2;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5120e;

    public /* synthetic */ a(MroCartService mroCartService, MroCartContext mroCartContext, boolean z, Map map) {
        this.f5118c = mroCartService;
        this.f5119d = mroCartContext;
        this.b = z;
        this.f5120e = map;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f5117a;
        boolean z = this.b;
        Object obj2 = this.f5120e;
        Object obj3 = this.f5119d;
        Object obj4 = this.f5118c;
        switch (i2) {
            case 0:
                androidx.compose.ui.graphics.i iVar = (androidx.compose.ui.graphics.i) obj3;
                androidx.compose.ui.graphics.q qVar = (androidx.compose.ui.graphics.q) obj2;
                androidx.compose.ui.node.h0 h0Var = (androidx.compose.ui.node.h0) obj;
                h0Var.a();
                androidx.compose.ui.graphics.drawscope.b bVar = h0Var.f7814a;
                if (!((Boolean) ((Function0) obj4).invoke()).booleanValue()) {
                    return Unit.f87273a;
                }
                if (z) {
                    long jE0 = bVar.E0();
                    androidx.work.impl.model.z zVar = bVar.b;
                    long jY = zVar.y();
                    zVar.k().save();
                    try {
                        ((androidx.appcompat.app.v) zVar.b).x(-1.0f, 1.0f, jE0);
                        bVar.c(iVar, qVar);
                    } finally {
                        defpackage.w.C(zVar, jY);
                    }
                } else {
                    bVar.c(iVar, qVar);
                }
                return Unit.f87273a;
            case 1:
                androidx.compose.foundation.lazy.grid.h hVar = (androidx.compose.foundation.lazy.grid.h) obj;
                hVar.getClass();
                t1.h(hVar, (List) obj4, (in.swiggy.android.widget.compose.factory.a) obj3, (androidx.compose.foundation.lazy.grid.y) obj2, this.b, 0);
                return Unit.f87273a;
            case 2:
                return MroCartService.retainLastInteractedCartMetadata$lambda$0((MroCartService) obj4, (MroCartContext) obj3, z, (Map) obj2, (MroRetainedState) obj);
            case 3:
                ArrayList arrayList = (ArrayList) obj3;
                androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj;
                lVar.getClass();
                lVar.n(arrayList.size(), new androidx.compose.runtime.s0(23, new in.swiggy.android.dosplitbill.presentation.ui.c(24), arrayList), new in.swiggy.android.accounts.components.ui.screen.s(6, arrayList), new androidx.compose.runtime.internal.f(new in.swiggy.android.track.v4.ui.orderinfo.b(arrayList, (Function0) obj4, (Function1) obj2, z), true, 2039820996));
                return Unit.f87273a;
            default:
                String str = (String) obj4;
                String str2 = ((in.swiggy.android.widget.discovery.facets.compose.kit.b) obj3).f70641a;
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj2;
                in.swiggy.android.widget.discovery.facets.compose.kit.b bVar2 = (in.swiggy.android.widget.discovery.facets.compose.kit.b) obj;
                bVar2.getClass();
                String str3 = bVar2.f70641a;
                boolean z2 = this.b;
                if (str != null) {
                    String str4 = bVar2.f70642c;
                    String str5 = bVar2.f70643d;
                    if (Intrinsics.e(str4, str)) {
                        int i3 = in.swiggy.android.widget.discovery.facets.compose.factory.b.f70562a[bVar2.f70649j.ordinal()];
                        if (i3 != 1) {
                            return i3 != 6 ? bVar2 : in.swiggy.android.widget.discovery.facets.compose.factory.c.w(bVar2, linkedHashSet);
                        }
                        if (str5 == null && Intrinsics.e(str3, str2)) {
                            return in.swiggy.android.widget.discovery.facets.compose.kit.b.a(bVar2, null, null, z2, null, null, null, null, 67108831);
                        }
                        return str5 == null ? bVar2 : in.swiggy.android.widget.discovery.facets.compose.kit.b.a(bVar2, null, null, CollectionsKt.N(linkedHashSet, str5), null, null, null, null, 67108831);
                    }
                }
                return Intrinsics.e(str3, str2) ? in.swiggy.android.widget.discovery.facets.compose.kit.b.a(bVar2, null, null, z2, null, null, null, null, 67108831) : bVar2;
        }
    }

    public /* synthetic */ a(String str, in.swiggy.android.widget.discovery.facets.compose.kit.b bVar, boolean z, LinkedHashSet linkedHashSet, in.swiggy.android.widget.discovery.facets.compose.factory.c cVar) {
        this.f5118c = str;
        this.f5119d = bVar;
        this.b = z;
        this.f5120e = linkedHashSet;
    }

    public /* synthetic */ a(ArrayList arrayList, Function0 function0, Function1 function1, boolean z) {
        this.f5119d = arrayList;
        this.f5120e = function1;
        this.f5118c = function0;
        this.b = z;
    }

    public /* synthetic */ a(List list, in.swiggy.android.widget.compose.factory.a aVar, androidx.compose.foundation.lazy.grid.y yVar, boolean z) {
        this.f5118c = list;
        this.f5119d = aVar;
        this.f5120e = yVar;
        this.b = z;
    }

    public /* synthetic */ a(Function0 function0, boolean z, androidx.compose.ui.graphics.i iVar, androidx.compose.ui.graphics.q qVar) {
        this.f5118c = function0;
        this.b = z;
        this.f5119d = iVar;
        this.f5120e = qVar;
    }
}
