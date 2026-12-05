package in.swiggy.android.mxn.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import app.rive.runtime.kotlin.RiveAnimationView;
import app.rive.runtime.kotlin.controllers.RiveFileController;
import app.rive.runtime.kotlin.core.Artboard;
import app.rive.runtime.kotlin.core.StateMachineInstance;
import app.rive.runtime.kotlin.core.ViewModelInstance;
import app.rive.runtime.kotlin.core.errors.ViewModelException;
import app.rive.runtime.kotlin.renderers.RiveArtboardRenderer;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.feature.referral.model.ContactSyncReferralDataKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class n0 extends m0 {
    public in.swiggy.android.imshoppinglist.shoppingListV2.popup.g A;
    public long B;
    public final ConstraintLayout z;

    /* JADX WARN: Illegal instructions before constructor call */
    public n0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, null);
        super(gVar, view, (RiveAnimationView) objArrX[2], (AppCompatImageView) objArrX[1]);
        this.B = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.z = constraintLayout;
        constraintLayout.setTag(null);
        ((RiveAnimationView) this.w).setTag(null);
        ((AppCompatImageView) this.x).setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 16;
            }
            return true;
        }
        if (i2 != 5) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.y = (in.swiggy.android.rive.e) obj;
        synchronized (this) {
            this.B |= 64;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:184:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:185:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:188:0x041d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0073  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00da  */
    /* JADX WARN: Code duplicated, block: B:61:0x00df  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:76:0x0109  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r18v12 */
    /* JADX WARN: Type inference failed for: r18v13 */
    /* JADX WARN: Type inference failed for: r18v14 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r47v0, types: [androidx.databinding.z, in.swiggy.android.mxn.databinding.m0, in.swiggy.android.mxn.databinding.n0] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        boolean z2;
        int i2;
        in.swiggy.android.rive.p pVar;
        boolean z3;
        RiveFileController.RiveEventListener riveEventListener;
        String str;
        int i3;
        Drawable drawable;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar;
        String str2;
        boolean z4;
        in.swiggy.android.dls.titleBar.delegate.f fVar;
        int i4;
        boolean z5;
        String str3;
        ?? r18;
        RiveArtboardRenderer artboardRenderer;
        String str4;
        ?? r19;
        RiveAnimationView riveAnimationView;
        coil3.svg.internal.a aVar;
        RiveAnimationView riveAnimationView2;
        String str5;
        Drawable drawable2;
        RiveFileController.RiveEventListener riveEventListener2;
        boolean z6;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.rive.e eVar = (in.swiggy.android.rive.e) this.y;
        ?? r110 = 194;
        if ((255 & j2) != 0) {
            if ((j2 & 193) != 0) {
                if (eVar != null) {
                    observableField = eVar.Q;
                    j5 = 224;
                    i2 = eVar.f62918m;
                    i3 = eVar.f62917l;
                    j6 = 200;
                    drawable2 = (Drawable) eVar.F.getF87262a();
                } else {
                    j5 = 224;
                    j6 = 200;
                    i2 = 0;
                    i3 = 0;
                    observableField = null;
                    drawable2 = null;
                }
                R(0, observableField);
                str5 = observableField != null ? (String) observableField.e() : null;
            } else {
                j5 = 224;
                j6 = 200;
                i2 = 0;
                i3 = 0;
                str5 = null;
                drawable2 = null;
            }
            if ((j2 & 194) == 0) {
                pVar = null;
            } else {
                ObservableField observableField2 = eVar != null ? eVar.N : null;
                R(1, observableField2);
                if (observableField2 != null) {
                    pVar = (in.swiggy.android.rive.p) observableField2.e();
                } else {
                    pVar = null;
                }
            }
            if ((j2 & 192) == 0 || eVar == null) {
                j7 = 208;
                riveEventListener2 = null;
                gVar = null;
                str2 = null;
            } else {
                riveEventListener2 = (RiveFileController.RiveEventListener) eVar.y1.getF87262a();
                j7 = 208;
                gVar = this.A;
                if (gVar == null) {
                    gVar = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(27);
                    this.A = gVar;
                }
                gVar.b = eVar;
                str2 = eVar.S;
            }
            if ((j2 & 196) != 0) {
                j4 = 196;
                ObservableBoolean observableBoolean4 = eVar != null ? eVar.R : null;
                R(2, observableBoolean4);
                z4 = observableBoolean4 != null ? observableBoolean4.b : false;
                if ((j2 & j7) != 0) {
                    if (eVar != null) {
                        fVar = eVar.x1;
                        observableBoolean3 = eVar.C0;
                    } else {
                        observableBoolean3 = null;
                        fVar = null;
                    }
                    R(4, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z3 = observableBoolean3.b;
                    } else {
                        z3 = false;
                    }
                } else {
                    z3 = false;
                    fVar = null;
                }
                if ((j2 & j6) != 0) {
                    if (eVar != null) {
                        observableBoolean2 = eVar.c1;
                    } else {
                        observableBoolean2 = null;
                    }
                    j3 = j2;
                    R(3, observableBoolean2);
                    z6 = observableBoolean2 != null ? observableBoolean2.b : false;
                    if ((j3 & j5) == 0) {
                        z = z6;
                        z2 = false;
                    } else {
                        if (eVar != null) {
                            observableBoolean = eVar.P;
                        } else {
                            observableBoolean = null;
                        }
                        R(5, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z7 = z6;
                            z2 = observableBoolean.b;
                            z = z7;
                        } else {
                            z = z6;
                            z2 = false;
                        }
                    }
                    str = str5;
                    riveEventListener = riveEventListener2;
                    drawable = drawable2;
                } else {
                    j3 = j2;
                }
                if ((j3 & j5) == 0) {
                    z = z6;
                    z2 = false;
                } else {
                    if (eVar != null) {
                        observableBoolean = eVar.P;
                    } else {
                        observableBoolean = null;
                    }
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z8 = z6;
                        z2 = observableBoolean.b;
                        z = z8;
                    } else {
                        z = z6;
                        z2 = false;
                    }
                }
                str = str5;
                riveEventListener = riveEventListener2;
                drawable = drawable2;
            } else {
                j4 = 196;
            }
            if ((j2 & j7) != 0) {
                if (eVar != null) {
                    fVar = eVar.x1;
                    observableBoolean3 = eVar.C0;
                } else {
                    observableBoolean3 = null;
                    fVar = null;
                }
                R(4, observableBoolean3);
                if (observableBoolean3 != null) {
                    z3 = observableBoolean3.b;
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
                fVar = null;
            }
            if ((j2 & j6) != 0) {
                if (eVar != null) {
                    observableBoolean2 = eVar.c1;
                } else {
                    observableBoolean2 = null;
                }
                j3 = j2;
                R(3, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j3 & j5) == 0) {
                    z = z6;
                    z2 = false;
                } else {
                    if (eVar != null) {
                        observableBoolean = eVar.P;
                    } else {
                        observableBoolean = null;
                    }
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z9 = z6;
                        z2 = observableBoolean.b;
                        z = z9;
                    } else {
                        z = z6;
                        z2 = false;
                    }
                }
                str = str5;
                riveEventListener = riveEventListener2;
                drawable = drawable2;
            } else {
                j3 = j2;
            }
            if ((j3 & j5) == 0) {
                z = z6;
                z2 = false;
            } else {
                if (eVar != null) {
                    observableBoolean = eVar.P;
                } else {
                    observableBoolean = null;
                }
                R(5, observableBoolean);
                if (observableBoolean != null) {
                    boolean z10 = z6;
                    z2 = observableBoolean.b;
                    z = z10;
                } else {
                    z = z6;
                    z2 = false;
                }
            }
            str = str5;
            riveEventListener = riveEventListener2;
            drawable = drawable2;
        } else {
            j3 = j2;
            j4 = 196;
            j5 = 224;
            j6 = 200;
            j7 = 208;
            z = false;
            z2 = false;
            i2 = 0;
            pVar = null;
            z3 = false;
            riveEventListener = null;
            str = null;
            i3 = 0;
            drawable = null;
            gVar = null;
            str2 = null;
            z4 = false;
            fVar = null;
        }
        if ((j3 & 192) != 0) {
            if (androidx.databinding.z.p >= 4) {
                this.z.setContentDescription(str2);
            }
            com.facebook.appevents.c.k0((RiveAnimationView) this.w, i2);
            com.facebook.appevents.c.l0((RiveAnimationView) this.w, i3);
            RiveAnimationView riveAnimationView3 = (RiveAnimationView) this.w;
            riveAnimationView3.getClass();
            if (riveEventListener != null) {
                riveAnimationView3.addEventListener(riveEventListener);
            }
            com.facebook.appevents.c.o0((AppCompatImageView) this.x, gVar);
            com.facebook.appevents.c.k0((AppCompatImageView) this.x, i2);
            com.facebook.appevents.c.l0((AppCompatImageView) this.x, i3);
        }
        if ((j3 & j4) != 0) {
            com.facebook.appevents.c.z0((RiveAnimationView) this.w, z4);
        }
        if ((j3 & j6) != 0) {
            RiveAnimationView riveAnimationView4 = (RiveAnimationView) this.w;
            riveAnimationView4.getClass();
            riveAnimationView4.setTag(in.swiggy.android.rive.f.rive_should_play_tag, Boolean.valueOf(z));
            if (z) {
                RiveFileController.play$default(riveAnimationView4.getController(), null, null, false, 7, null);
                Object tag = riveAnimationView4.getTag(in.swiggy.android.rive.f.rive_gyroscope_helper_tag);
                in.swiggy.android.rive.n nVar = tag instanceof in.swiggy.android.rive.n ? (in.swiggy.android.rive.n) tag : null;
                if (nVar != null) {
                    nVar.b();
                }
            } else {
                riveAnimationView4.getController().pause();
                Object tag2 = riveAnimationView4.getTag(in.swiggy.android.rive.f.rive_gyroscope_helper_tag);
                in.swiggy.android.rive.n nVar2 = tag2 instanceof in.swiggy.android.rive.n ? (in.swiggy.android.rive.n) tag2 : null;
                if (nVar2 != null) {
                    nVar2.c();
                }
            }
        }
        if ((j3 & 194) != 0) {
            RiveAnimationView riveAnimationView5 = (RiveAnimationView) this.w;
            z5 = z3;
            riveAnimationView5.getClass();
            try {
                if (pVar != null) {
                    str3 = str;
                    try {
                        coil3.svg.internal.a aVar2 = pVar.f62943a;
                        in.swiggy.android.rive.o.g(riveAnimationView5);
                        if (aVar2 instanceof in.swiggy.android.rive.r) {
                            r110 = drawable;
                            riveAnimationView5.setAssetLoader(null);
                            try {
                                riveAnimationView2 = riveAnimationView5;
                                try {
                                    riveAnimationView2.setRiveBytes(((in.swiggy.android.rive.r) aVar2).b, pVar.b, pVar.f62944c, pVar.f62945d, pVar.f62946e, pVar.f62947f, pVar.f62948g, pVar.f62949h, pVar.f62950i);
                                } catch (ViewModelException e2) {
                                    e = e2;
                                    in.swiggy.android.commons.utils.w.i(ContactSyncReferralDataKt.MEDIA_TYPE_RIVE, "setRiveBytes: autoBind failed, retrying without autoBind url=" + pVar.f62953l + " error=" + e.getMessage(), e);
                                    riveAnimationView2.setRiveBytes(((in.swiggy.android.rive.r) pVar.f62943a).b, pVar.b, pVar.f62944c, pVar.f62945d, pVar.f62946e, false, pVar.f62948g, pVar.f62949h, pVar.f62950i);
                                }
                            } catch (ViewModelException e3) {
                                e = e3;
                                riveAnimationView2 = riveAnimationView5;
                            }
                            riveAnimationView = riveAnimationView2;
                        } else {
                            riveAnimationView = riveAnimationView5;
                            r110 = drawable;
                            if (!(aVar2 instanceof in.swiggy.android.rive.s)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            try {
                                riveAnimationView.setRiveFile(((in.swiggy.android.rive.s) aVar2).b, pVar.b, pVar.f62944c, pVar.f62945d, pVar.f62946e, pVar.f62947f, pVar.f62948g, pVar.f62949h, pVar.f62950i);
                                aVar = aVar2;
                            } catch (ViewModelException e4) {
                                aVar = aVar2;
                                in.swiggy.android.commons.utils.w.i(ContactSyncReferralDataKt.MEDIA_TYPE_RIVE, "setRiveBytes: autoBind failed, retrying without autoBind url=" + pVar.f62953l + " error=" + e4.getMessage(), e4);
                                riveAnimationView.setRiveFile(((in.swiggy.android.rive.s) aVar).b, pVar.b, pVar.f62944c, pVar.f62945d, pVar.f62946e, false, pVar.f62948g, pVar.f62949h, pVar.f62950i);
                            }
                            ViewModelInstance viewModelInstance = ((in.swiggy.android.rive.s) aVar).f62956c;
                            if (viewModelInstance != null) {
                                kotlinx.coroutines.d0 d0Var = pVar.n;
                                if (d0Var != null) {
                                    in.swiggy.android.rive.o.a(riveAnimationView, viewModelInstance, pVar.f62954m, d0Var);
                                } else {
                                    RiveFileController controller = riveAnimationView.getController();
                                    List<StateMachineInstance> stateMachines = controller.getStateMachines();
                                    if (stateMachines.isEmpty()) {
                                        Artboard activeArtboard = controller.getActiveArtboard();
                                        if (activeArtboard == null) {
                                            activeArtboard = null;
                                        }
                                        if (activeArtboard != null) {
                                            activeArtboard.setViewModelInstance(viewModelInstance);
                                        }
                                    } else {
                                        Iterator it = stateMachines.iterator();
                                        while (it.hasNext()) {
                                            ((StateMachineInstance) it.next()).setViewModelInstance(viewModelInstance);
                                        }
                                    }
                                }
                            }
                        }
                        for (Pair pair : pVar.f62951j) {
                            riveAnimationView.setTextRunValue((String) pair.f87263a, (String) pair.b);
                        }
                        Object tag3 = riveAnimationView.getTag(in.swiggy.android.rive.f.rive_gyroscope_helper_tag);
                        in.swiggy.android.rive.n nVar3 = tag3 instanceof in.swiggy.android.rive.n ? (in.swiggy.android.rive.n) tag3 : null;
                        if (nVar3 != null) {
                            nVar3.c();
                        }
                        riveAnimationView.setTag(in.swiggy.android.rive.f.rive_gyroscope_helper_tag, null);
                        boolean z11 = pVar.f62947f;
                        String str6 = pVar.f62945d;
                        if (!z11 ? false : in.swiggy.android.swiggylynx.utils.f.v(riveAnimationView, str6)) {
                            Context context = riveAnimationView.getContext();
                            context.getClass();
                            in.swiggy.android.rive.n nVarJ = in.swiggy.android.swiggylynx.utils.f.j(context, riveAnimationView, str6, pVar.o);
                            if (nVarJ != null) {
                                riveAnimationView.setTag(in.swiggy.android.rive.f.rive_gyroscope_helper_tag, nVarJ);
                                nVarJ.b();
                            }
                        }
                        Function1 function1 = pVar.p;
                        if (function1 != null) {
                            function1.invoke(Boolean.valueOf(in.swiggy.android.swiggylynx.utils.f.v(riveAnimationView, pVar.f62945d)));
                        }
                        if (Intrinsics.e(riveAnimationView.getTag(in.swiggy.android.rive.f.rive_should_play_tag), Boolean.TRUE)) {
                            RiveFileController.play$default(riveAnimationView.getController(), null, null, false, 7, null);
                        }
                        HashMap map = new HashMap();
                        map.put("isSuccess", "true");
                        map.put("asset", pVar.f62953l);
                        pVar.f62952k.a("rive_render", map);
                        r19 = r110;
                    } catch (Exception e5) {
                        e = e5;
                        r110 = drawable;
                        if (pVar != null) {
                            str4 = pVar.f62953l;
                        } else {
                            str4 = null;
                        }
                        String simpleName = e.getClass().getSimpleName();
                        String message = e.getMessage();
                        i4 = i2;
                        StringBuilder sbW = defpackage.w.w("setRiveBytes: FAILED url=", str4, " error=", simpleName, ComposeSessionReplayConstants.Formats.COLON_SPACE);
                        sbW.append(message);
                        in.swiggy.android.commons.utils.w.i(ContactSyncReferralDataKt.MEDIA_TYPE_RIVE, sbW.toString(), e);
                        in.swiggy.android.commons.utils.w.k(e);
                        r18 = r110;
                        if (pVar != null) {
                            HashMap mapP = androidx.compose.ui.unit.a.p("isSuccess", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                            mapP.put("asset", pVar.f62953l);
                            pVar.f62952k.a("rive_render", mapP);
                            r18 = r110;
                        }
                    }
                } else {
                    str3 = str;
                    r19 = drawable;
                    in.swiggy.android.rive.o.g(riveAnimationView5);
                }
                i4 = i2;
                r18 = r19;
            } catch (Exception e6) {
                e = e6;
                if (pVar != null) {
                    str4 = pVar.f62953l;
                } else {
                    str4 = null;
                }
                String simpleName2 = e.getClass().getSimpleName();
                String message2 = e.getMessage();
                i4 = i2;
                StringBuilder sbW2 = defpackage.w.w("setRiveBytes: FAILED url=", str4, " error=", simpleName2, ComposeSessionReplayConstants.Formats.COLON_SPACE);
                sbW2.append(message2);
                in.swiggy.android.commons.utils.w.i(ContactSyncReferralDataKt.MEDIA_TYPE_RIVE, sbW2.toString(), e);
                in.swiggy.android.commons.utils.w.k(e);
                r18 = r110;
                if (pVar != null) {
                    HashMap mapP2 = androidx.compose.ui.unit.a.p("isSuccess", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                    mapP2.put("asset", pVar.f62953l);
                    pVar.f62952k.a("rive_render", mapP2);
                    r18 = r110;
                }
            }
        } else {
            i4 = i2;
            z5 = z3;
            str3 = str;
            r18 = drawable;
        }
        if ((j3 & j7) != 0) {
            RiveAnimationView riveAnimationView6 = (RiveAnimationView) this.w;
            riveAnimationView6.getClass();
            fVar.getClass();
            if (!z5 && (artboardRenderer = riveAnimationView6.getArtboardRenderer()) != null) {
                float averageFps = artboardRenderer.getHasCppObject() ? artboardRenderer.getAverageFps() : -1.0f;
                HashMap map2 = new HashMap();
                map2.put("fps", String.valueOf(averageFps));
                in.swiggy.android.rive.e eVar2 = (in.swiggy.android.rive.e) fVar.b;
                map2.put("asset", eVar2.f62916k.a().e());
                in.swiggy.android.analytics.newrelic.b bVar = eVar2.C;
                if (bVar == null) {
                    Intrinsics.l("newrelicPerformanceUtils");
                    throw null;
                }
                bVar.a("rive_fps_metric", map2);
            }
        }
        if ((j3 & j5) != 0) {
            com.facebook.appevents.c.z0((AppCompatImageView) this.x, z2);
        }
        if ((j3 & 193) != 0) {
            com.google.android.play.core.splitinstall.l.F((AppCompatImageView) this.x, str3, i3, i4, r18, BucketKey$BucketKeyValue.MODERATE_LOW);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 128L;
        }
        C();
    }
}
