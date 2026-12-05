package in.swiggy.android.overlays.impl;

import com.swiggy.sf.foundation.gateway.v1.OverlayPollingRequest;
import com.swiggy.sf.foundation.gateway.v1.OverlayResponse;
import com.swiggy.sf.foundation.gateway.v1.ReturnPollInfo;
import com.swiggy.sf.foundation.gateway.v1.TrackCroutonRequest;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.overlays.c;
import in.swiggy.android.overlays.network.b;
import in.swiggy.android.overlays.network.d;
import in.swiggy.android.overlays.network.e;
import in.swiggy.android.overlays.network.g;
import in.swiggy.android.overlays.network.h;
import in.swiggy.android.overlays.network.j;
import in.swiggy.android.overlays.network.k;
import in.swiggy.android.overlays.trackCrouton.dataSource.CroutonSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.overlays.network.a f61424a;
    public final q0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0 f61425c;

    public a(in.swiggy.android.overlays.network.a aVar) {
        this.f61424a = aVar;
        q0 q0VarA = i.a(null);
        this.b = q0VarA;
        this.f61425c = q0VarA;
    }

    public static OverlayPollingRequest a(k kVar) {
        ArrayList arrayList = new ArrayList();
        for (b bVar : kVar.a()) {
            List listB = bVar.b();
            String strA = bVar.a();
            List<j> listC = bVar.c();
            ArrayList arrayList2 = new ArrayList(b0.q(listC, 10));
            for (j jVar : listC) {
                arrayList2.add(new ReturnPollInfo(jVar.a(), jVar.b(), null, 4, null));
            }
            arrayList.add(new TrackCroutonRequest(strA, listB, arrayList2, null, 8, null));
        }
        return new OverlayPollingRequest(arrayList, null, 2, null);
    }

    public static h c(Response response, in.swiggy.android.overlays.network.i iVar) {
        if (response.isSuccessful()) {
            OverlayResponse overlayResponse = (OverlayResponse) response.body();
            if (overlayResponse != null) {
                return StringsKt.K(overlayResponse.getError(), "session", false) ? d.f61430a : new g(overlayResponse.getPage_overlays(), iVar);
            }
            return new in.swiggy.android.overlays.network.c();
        }
        String strMessage = response.message();
        if (strMessage == null) {
            strMessage = String.valueOf(response.code());
        }
        return new e(strMessage);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x007f A[ADDED_TO_REGION, REMOVE, RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0080  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0048 -> B:25:0x004b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof in.swiggy.android.overlays.impl.OverlayAPIStoreImpl$getNewValue$1
            if (r0 == 0) goto L13
            r0 = r9
            in.swiggy.android.overlays.impl.OverlayAPIStoreImpl$getNewValue$1 r0 = (in.swiggy.android.overlays.impl.OverlayAPIStoreImpl$getNewValue$1) r0
            int r1 = r0.f61417d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f61417d = r1
            goto L18
        L13:
            in.swiggy.android.overlays.impl.OverlayAPIStoreImpl$getNewValue$1 r0 = new in.swiggy.android.overlays.impl.OverlayAPIStoreImpl$getNewValue$1
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.b
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f61417d
            java.lang.String r3 = ""
            java.lang.String r4 = "OverlayAPIStore"
            r5 = 1
            if (r2 == 0) goto L38
            if (r2 != r5) goto L31
            int r2 = r0.f61415a
            kotlin.l.b(r9)     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L2f
            goto L4b
        L2d:
            r9 = move-exception
            goto L6a
        L2f:
            r8 = move-exception
            goto L86
        L31:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r8)
            r8 = 0
            return r8
        L38:
            kotlin.l.b(r9)
            r9 = 0
        L3c:
            int r2 = r9 + 1
            in.swiggy.android.overlays.network.a r9 = r8.f61424a     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L2f
            r0.f61415a = r2     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L2f
            r0.f61417d = r5     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L2f
            java.lang.Object r9 = r9.b(r0)     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L2f
            if (r9 != r1) goto L4b
            return r1
        L4b:
            retrofit2.Response r9 = (retrofit2.Response) r9     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L2f
            in.swiggy.android.overlays.network.i r6 = new in.swiggy.android.overlays.network.i     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L2f
            in.swiggy.android.overlays.trackCrouton.dataSource.CroutonSource r7 = in.swiggy.android.overlays.trackCrouton.dataSource.CroutonSource.OVERLAYS     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L2f
            r6.<init>(r7)     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L2f
            in.swiggy.android.overlays.network.h r9 = c(r9, r6)     // Catch: java.lang.Exception -> L59
            goto L7a
        L59:
            r9 = move-exception
            in.swiggy.android.commons.utils.w.l(r4, r9)     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L2f
            in.swiggy.android.overlays.network.e r6 = new in.swiggy.android.overlays.network.e     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L2f
            java.lang.String r9 = r9.getMessage()     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L2f
            if (r9 != 0) goto L66
            r9 = r3
        L66:
            r6.<init>(r9)     // Catch: java.lang.Exception -> L2d java.util.concurrent.CancellationException -> L2f
            goto L79
        L6a:
            in.swiggy.android.commons.utils.w.l(r4, r9)
            in.swiggy.android.overlays.network.e r6 = new in.swiggy.android.overlays.network.e
            java.lang.String r9 = r9.getMessage()
            if (r9 != 0) goto L76
            r9 = r3
        L76:
            r6.<init>(r9)
        L79:
            r9 = r6
        L7a:
            boolean r6 = r9 instanceof in.swiggy.android.overlays.network.e
            if (r6 != 0) goto L80
            return r9
        L80:
            r6 = 3
            if (r2 < r6) goto L84
            return r9
        L84:
            r9 = r2
            goto L3c
        L86:
            kotlin.coroutines.CoroutineContext r9 = r0.getContext()
            kotlinx.coroutines.n.n(r9)
            in.swiggy.android.commons.utils.w.l(r4, r8)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.overlays.impl.a.b(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ContinuationImpl continuationImpl) {
        OverlayAPIStoreImpl$refreshOverlays$1 overlayAPIStoreImpl$refreshOverlays$1;
        q0 q0Var;
        if (continuationImpl instanceof OverlayAPIStoreImpl$refreshOverlays$1) {
            overlayAPIStoreImpl$refreshOverlays$1 = (OverlayAPIStoreImpl$refreshOverlays$1) continuationImpl;
            int i2 = overlayAPIStoreImpl$refreshOverlays$1.f61420d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                overlayAPIStoreImpl$refreshOverlays$1.f61420d = i2 - Integer.MIN_VALUE;
            } else {
                overlayAPIStoreImpl$refreshOverlays$1 = new OverlayAPIStoreImpl$refreshOverlays$1(this, continuationImpl);
            }
        } else {
            overlayAPIStoreImpl$refreshOverlays$1 = new OverlayAPIStoreImpl$refreshOverlays$1(this, continuationImpl);
        }
        Object obj = overlayAPIStoreImpl$refreshOverlays$1.b;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = overlayAPIStoreImpl$refreshOverlays$1.f61420d;
        if (i3 == 0) {
            l.b(obj);
            q0 q0Var2 = this.b;
            overlayAPIStoreImpl$refreshOverlays$1.f61418a = q0Var2;
            overlayAPIStoreImpl$refreshOverlays$1.f61420d = 1;
            Object objB = b(overlayAPIStoreImpl$refreshOverlays$1);
            if (objB == obj2) {
                return obj2;
            }
            obj = objB;
            q0Var = q0Var2;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            q0Var = overlayAPIStoreImpl$refreshOverlays$1.f61418a;
            l.b(obj);
        }
        q0Var.k(obj);
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object e(k kVar, ContinuationImpl continuationImpl) {
        OverlayAPIStoreImpl$updateOverlays$1 overlayAPIStoreImpl$updateOverlays$1;
        h eVar;
        OverlayResponse.Overlay overlay;
        OverlayResponse.Overlay overlay2;
        OverlayResponse.Overlay overlay3;
        OverlayResponse.Overlay overlay4;
        List<OverlayResponse.Overlay> overlays;
        List<OverlayResponse.Overlay> overlays2;
        Object next;
        List<OverlayResponse.Overlay> overlays3;
        Object next2;
        Object next3;
        Object next4;
        k kVar2;
        if (continuationImpl instanceof OverlayAPIStoreImpl$updateOverlays$1) {
            overlayAPIStoreImpl$updateOverlays$1 = (OverlayAPIStoreImpl$updateOverlays$1) continuationImpl;
            int i2 = overlayAPIStoreImpl$updateOverlays$1.f61423d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                overlayAPIStoreImpl$updateOverlays$1.f61423d = i2 - Integer.MIN_VALUE;
            } else {
                overlayAPIStoreImpl$updateOverlays$1 = new OverlayAPIStoreImpl$updateOverlays$1(this, continuationImpl);
            }
        } else {
            overlayAPIStoreImpl$updateOverlays$1 = new OverlayAPIStoreImpl$updateOverlays$1(this, continuationImpl);
        }
        Object objA = overlayAPIStoreImpl$updateOverlays$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = overlayAPIStoreImpl$updateOverlays$1.f61423d;
        try {
            if (i3 == 0) {
                l.b(objA);
                OverlayPollingRequest overlayPollingRequestA = a(kVar);
                in.swiggy.android.overlays.network.a aVar = this.f61424a;
                overlayAPIStoreImpl$updateOverlays$1.f61421a = kVar;
                overlayAPIStoreImpl$updateOverlays$1.f61423d = 1;
                objA = aVar.a(overlayPollingRequestA, overlayAPIStoreImpl$updateOverlays$1);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
                kVar2 = kVar;
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kVar2 = overlayAPIStoreImpl$updateOverlays$1.f61421a;
                l.b(objA);
            }
            try {
                eVar = c((Response) objA, kVar2.b());
            } catch (Exception e2) {
                w.l("OverlayAPIStore", e2);
                String message = e2.getMessage();
                if (message == null) {
                    message = "";
                }
                eVar = new e(message);
            }
        } catch (CancellationException e3) {
            n.n(overlayAPIStoreImpl$updateOverlays$1.getContext());
            w.l("OverlayAPIStore", e3);
            throw e3;
        } catch (Exception e4) {
            w.l("OverlayAPIStore", e4);
            String message2 = e4.getMessage();
            eVar = new e(message2 != null ? message2 : "");
        }
        q0 q0Var = this.b;
        h hVar = (h) q0Var.getValue();
        if ((hVar instanceof g) && (eVar instanceof g)) {
            CroutonSource croutonSourceB = in.swiggy.android.overlays.utils.a.b(hVar);
            CroutonSource croutonSourceB2 = in.swiggy.android.overlays.utils.a.b(eVar);
            g gVar = (g) eVar;
            in.swiggy.android.overlays.network.i iVar = gVar.b;
            List list = gVar.f61432a;
            OverlayResponse.PageOverlay pageOverlay = (OverlayResponse.PageOverlay) CollectionsKt.firstOrNull(list);
            if (pageOverlay != null) {
                Iterator<T> it = pageOverlay.getOverlays().iterator();
                do {
                    if (!it.hasNext()) {
                        next4 = null;
                        break;
                    }
                    next4 = it.next();
                } while (!Intrinsics.e(((OverlayResponse.Overlay) next4).getName(), OverlayResponse.OverlayName.OVERLAY_NAME_TRACK.INSTANCE));
                overlay = (OverlayResponse.Overlay) next4;
            } else {
                overlay = null;
            }
            OverlayResponse.PageOverlay pageOverlay2 = (OverlayResponse.PageOverlay) CollectionsKt.firstOrNull(list);
            if (pageOverlay2 != null) {
                Iterator<T> it2 = pageOverlay2.getOverlays().iterator();
                do {
                    if (!it2.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it2.next();
                } while (!Intrinsics.e(((OverlayResponse.Overlay) next3).getName(), OverlayResponse.OverlayName.OVERLAY_NAME_FEEDBACK.INSTANCE));
                overlay2 = (OverlayResponse.Overlay) next3;
            } else {
                overlay2 = null;
            }
            List list2 = ((g) hVar).f61432a;
            OverlayResponse.PageOverlay pageOverlay3 = (OverlayResponse.PageOverlay) CollectionsKt.firstOrNull(list2);
            ArrayList arrayListH0 = CollectionsKt.h0(list2, pageOverlay3);
            if (pageOverlay3 == null || (overlays3 = pageOverlay3.getOverlays()) == null) {
                overlay3 = null;
            } else {
                Iterator<T> it3 = overlays3.iterator();
                do {
                    if (!it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                } while (!Intrinsics.e(((OverlayResponse.Overlay) next2).getName(), OverlayResponse.OverlayName.OVERLAY_NAME_TRACK.INSTANCE));
                overlay3 = (OverlayResponse.Overlay) next2;
            }
            if (pageOverlay3 == null || (overlays2 = pageOverlay3.getOverlays()) == null) {
                overlay4 = null;
            } else {
                Iterator<T> it4 = overlays2.iterator();
                do {
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                } while (!Intrinsics.e(((OverlayResponse.Overlay) next).getName(), OverlayResponse.OverlayName.OVERLAY_NAME_FEEDBACK.INSTANCE));
                overlay4 = (OverlayResponse.Overlay) next;
            }
            ArrayList arrayListH1 = (pageOverlay3 == null || (overlays = pageOverlay3.getOverlays()) == null) ? null : CollectionsKt.h0(CollectionsKt.h0(overlays, overlay3), overlay4);
            if (overlay != null && overlay3 != null) {
                boolean zEquals = overlay.equals(overlay3);
                boolean zE = Intrinsics.e(overlay2, overlay4);
                if (!zEquals || !zE) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(overlay);
                    if (overlay2 != null) {
                        arrayList.add(overlay2);
                    } else if (overlay4 != null) {
                        arrayList.add(overlay4);
                    }
                    if (arrayListH1 != null) {
                        arrayList.addAll(arrayListH1);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new OverlayResponse.PageOverlay(null, CollectionsKt.S(arrayList), null, 5, null));
                    arrayList2.addAll(CollectionsKt.S(arrayListH0));
                    q0Var.l(null, new g(new OverlayResponse(arrayList2, null, null, 6, null).getPage_overlays(), iVar));
                } else if (croutonSourceB != croutonSourceB2) {
                    q0Var.l(null, new g(list2, iVar));
                }
            }
        }
        return Unit.f87273a;
    }
}
