package com.moengage.core.internal.storage.database;

import com.moengage.pushbase.activities.PushClickDialogTracker;
import in.swiggy.android.dovoucher.viewmodels.j;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.widgetitem.dishfirst.h;
import in.swiggy.android.widgetitem.dishfirst.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2Connection;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24577a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f24578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f24579d;

    public /* synthetic */ b(int i2, in.swiggy.android.dovoucher.viewmodels.b bVar, int i3, int i4) {
        this.f24577a = i4;
        this.b = i2;
        this.f24579d = bVar;
        this.f24578c = i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.listingkit.handlers.c cVar;
        in.swiggy.android.listingkit.handlers.c cVar2;
        int i2 = this.f24577a;
        int i3 = this.f24578c;
        int iV = this.b;
        Object obj = this.f24579d;
        switch (i2) {
            case 0:
                StringBuilder sb = new StringBuilder();
                androidx.compose.ui.unit.a.y(sb, ((f) obj).f24591c, " onUpgrade() : Old version: ", iV, ", New version: ");
                sb.append(i3);
                return sb.toString();
            case 1:
                return PushClickDialogTracker.onTimeSelected$lambda$4((PushClickDialogTracker) obj, iV, i3);
            case 2:
                in.swiggy.android.dovoucher.viewmodels.f fVar = (in.swiggy.android.dovoucher.viewmodels.f) obj;
                if (iV <= 0) {
                    iV = ((Number) fVar.u.getF87262a()).intValue();
                } else if (i3 > 0) {
                    int iIntValue = ((Number) fVar.v.getF87262a()).intValue();
                    in.swiggy.android.commons.utils.contextservice.c cVar3 = fVar.q;
                    if (cVar3 == null) {
                        Intrinsics.l("contextService");
                        throw null;
                    }
                    iV = in.swiggy.android.commons.utils.c.V(i3, iV, iIntValue, cVar3);
                }
                return Integer.valueOf(iV);
            case 3:
                j jVar = (j) obj;
                if (iV <= 0) {
                    iV = ((Number) jVar.v.getF87262a()).intValue();
                } else if (i3 > 0) {
                    int iIntValue2 = ((Number) jVar.w.getF87262a()).intValue();
                    in.swiggy.android.commons.utils.contextservice.c cVar4 = jVar.q;
                    if (cVar4 == null) {
                        Intrinsics.l("contextService");
                        throw null;
                    }
                    iV = in.swiggy.android.commons.utils.c.V(i3, iV, iIntValue2, cVar4);
                }
                return Integer.valueOf(iV);
            case 4:
                h hVar = (h) obj;
                if (hVar.F0().c0(hVar.f79450a.getMenuItem()) > iV && (cVar = hVar.C) != null) {
                    cVar.I2(new in.swiggy.android.widgetitem.dishfirst.kit.actions.a(hVar.R0(), i3), hVar);
                }
                return Unit.f87273a;
            case 5:
                o oVar = (o) obj;
                if (oVar.l1() > iV && (cVar2 = oVar.n) != null) {
                    cVar2.I2(new in.swiggy.android.widgetitem.dishfirst.kit.actions.a((MenuItemV2Entity) oVar.Y1.getF87262a(), i3), oVar);
                }
                return Unit.f87273a;
            default:
                return Http2Connection.ReaderRunnable.ping$lambda$1((Http2Connection) obj, iV, i3);
        }
    }

    public /* synthetic */ b(Object obj, int i2, int i3, int i4) {
        this.f24577a = i4;
        this.f24579d = obj;
        this.b = i2;
        this.f24578c = i3;
    }
}
