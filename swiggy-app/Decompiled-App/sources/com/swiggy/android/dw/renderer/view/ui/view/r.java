package com.swiggy.android.dw.renderer.view.ui.view;

import com.swiggy.android.dw.schema.model.v2.g1;
import com.swiggy.android.dw.schema.properties.a5;
import com.swiggy.android.dw.schema.properties.b5;
import com.swiggy.android.dw.schema.properties.v6;
import com.swiggy.android.dw.schema.properties.w6;
import com.swiggy.android.dw.schema.properties.x4;
import com.swiggy.android.dw.schema.properties.x6;
import com.swiggy.android.dw.schema.properties.y6;
import kotlin.Unit;

/* JADX INFO: loaded from: classes4.dex */
public final class r implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25777a;
    public final /* synthetic */ s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g1 f25778c;

    public /* synthetic */ r(s sVar, g1 g1Var, int i2) {
        this.f25777a = i2;
        this.b = sVar;
        this.f25778c = g1Var;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f25777a;
        boolean z = false;
        s sVar = this.b;
        g1 g1Var = this.f25778c;
        switch (i2) {
            case 0:
                com.swiggy.android.dw.renderer.view.utils.analytics.l lVar = (com.swiggy.android.dw.renderer.view.utils.analytics.l) obj;
                b bVar = sVar.f25789l;
                com.swiggy.android.dw.renderer.view.h viewContext = sVar.getViewContext();
                androidx.concurrent.futures.q qVar = sVar.f25783f;
                com.swiggy.android.dw.renderer.view.utils.video.c cVar = sVar.f25790m;
                viewContext.getClass();
                lVar.getClass();
                viewContext.f25700k.a(lVar);
                if (!(lVar instanceof com.swiggy.android.dw.renderer.view.utils.analytics.b)) {
                    if (lVar instanceof com.swiggy.android.dw.renderer.view.utils.analytics.c) {
                        sVar.setVideoStateVolume(((com.swiggy.android.dw.renderer.view.utils.analytics.c) lVar).f25797a);
                    } else if (lVar instanceof com.swiggy.android.dw.renderer.view.utils.analytics.g) {
                        boolean z2 = ((com.swiggy.android.dw.renderer.view.utils.analytics.g) lVar).f25801a;
                        cVar.f25838c = z2;
                        if (z2) {
                            sVar.f();
                            sVar.n = kotlinx.coroutines.n.w(qVar, null, null, new VideoView$startTimerAndSetDurationText$1(sVar, null), 3);
                        } else {
                            sVar.f();
                        }
                    } else if (lVar instanceof com.swiggy.android.dw.renderer.view.utils.analytics.f) {
                        long j2 = ((com.swiggy.android.dw.renderer.view.utils.analytics.f) lVar).f25800a;
                        cVar.f25837a = j2;
                        l lVar2 = sVar.f25784g;
                        if (lVar2 != null) {
                            lVar2.setPlayerPosition(j2);
                        }
                        q qVar2 = sVar.f25785h;
                        if (qVar2 != null) {
                            qVar2.g();
                        }
                    } else if (lVar instanceof com.swiggy.android.dw.renderer.view.utils.analytics.i) {
                        sVar.f();
                        sVar.n = kotlinx.coroutines.n.w(qVar, null, null, new VideoView$startTimerAndSetDurationText$1(sVar, null), 3);
                    } else if (lVar instanceof com.swiggy.android.dw.renderer.view.utils.analytics.j) {
                        sVar.f();
                    } else if (lVar instanceof com.swiggy.android.dw.renderer.view.utils.analytics.d) {
                        in.swiggy.android.widget.instamart.item.kit.marker.c.G(bVar, false);
                        q qVar3 = sVar.f25785h;
                        if (qVar3 != null) {
                            qVar3.h();
                        }
                    } else if (lVar instanceof com.swiggy.android.dw.renderer.view.utils.analytics.e) {
                        y6 y6Var = g1Var.f26030g;
                        if (y6Var instanceof w6) {
                            l lVar3 = sVar.f25784g;
                            if (lVar3 != null) {
                                lVar3.setPlayerPosition(0L);
                            }
                        } else if (y6Var instanceof x6) {
                            sVar.f();
                            sVar.b();
                        } else {
                            if (!(y6Var instanceof v6)) {
                                androidx.work.impl.model.p.j();
                                return null;
                            }
                            int i3 = cVar.f25840e + 1;
                            cVar.f25840e = i3;
                            if (i3 < ((v6) y6Var).b) {
                                l lVar4 = sVar.f25784g;
                                if (lVar4 != null) {
                                    lVar4.setPlayerPosition(0L);
                                }
                            } else {
                                sVar.b();
                            }
                        }
                        q qVar4 = sVar.f25785h;
                        if (qVar4 != null) {
                            qVar4.g();
                        }
                    } else if (lVar instanceof com.swiggy.android.dw.renderer.view.utils.analytics.h) {
                        in.swiggy.android.widget.instamart.item.kit.marker.c.G(bVar, false);
                    } else {
                        if (!(lVar instanceof com.swiggy.android.dw.renderer.view.utils.analytics.k)) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        q qVar5 = sVar.f25785h;
                        if (qVar5 != null) {
                            qVar5.setVisibilityOfBufferingLoader$renderer_android_view(((com.swiggy.android.dw.renderer.view.utils.analytics.k) lVar).f25805a);
                        }
                    }
                }
                return Unit.f87273a;
            default:
                com.swiggy.android.dw.renderer.view.utils.analytics.r rVar = (com.swiggy.android.dw.renderer.view.utils.analytics.r) obj;
                b5 b5Var = g1Var.o;
                if (rVar == null) {
                    rVar = null;
                }
                if (rVar == null) {
                    return Unit.f87273a;
                }
                sVar.p = rVar;
                if (rVar instanceof com.swiggy.android.dw.renderer.view.utils.analytics.o) {
                    if (!(b5Var instanceof a5)) {
                        sVar.c(g1Var);
                    } else if (!sVar.q) {
                        sVar.q = true;
                        sVar.c(g1Var);
                    }
                } else if (rVar instanceof com.swiggy.android.dw.renderer.view.utils.analytics.q) {
                    com.swiggy.android.dw.renderer.view.utils.analytics.q qVar6 = (com.swiggy.android.dw.renderer.view.utils.analytics.q) rVar;
                    a5 a5Var = b5Var instanceof a5 ? (a5) b5Var : null;
                    if (a5Var == null) {
                        sVar.e();
                    } else {
                        if (a5Var.equals(x4.INSTANCE)) {
                            z = false;
                        } else if (kotlin.ranges.r.d(qVar6.f25810a, 0, 100) >= kotlin.ranges.r.d(a5Var.b, 0, 100)) {
                            z = true;
                        }
                        if (!z) {
                            sVar.e();
                        } else if (!sVar.q) {
                            sVar.q = true;
                            sVar.c(g1Var);
                        }
                    }
                } else {
                    if (!(rVar instanceof com.swiggy.android.dw.renderer.view.utils.analytics.p) && !rVar.equals(com.swiggy.android.dw.renderer.view.utils.analytics.n.f25807a)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    sVar.e();
                }
                return Unit.f87273a;
        }
    }
}
