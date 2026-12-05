package in.swiggy.android.imPdp.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import in.swiggy.android.commonsui.utils.TrackableObservableBoolean;
import in.swiggy.android.commonsui.utils.TrackableObservableField;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends z {
    public static final SparseIntArray J;
    public final ConstraintLayout A;
    public final View B;
    public final DLSLottieAnimationView C;
    public in.swiggy.android.imPdp.viewmodels.z D;
    public final DlsIcon E;
    public o F;
    public o G;
    public o H;
    public long I;
    public final FrameLayout w;
    public final FrameLayout x;
    public final View y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imPdp.m.rhs_ctas, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = z.x(gVar, view, 9, null, J);
        FrameLayout frameLayout = (FrameLayout) objArrX[2];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[5];
        View view2 = (View) objArrX[7];
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        View view3 = (View) objArrX[1];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[4];
        this.w = frameLayout;
        this.x = frameLayout2;
        this.y = view2;
        this.z = dlsTextView;
        this.A = constraintLayout;
        this.B = view3;
        this.C = dLSLottieAnimationView;
        this.I = -1L;
        frameLayout.setTag(null);
        DlsIcon dlsIcon = (DlsIcon) objArrX[3];
        this.E = dlsIcon;
        dlsIcon.setTag(null);
        frameLayout2.setTag(null);
        view2.setTag(null);
        dlsTextView.setTag(null);
        constraintLayout.setTag(null);
        view3.setTag(null);
        dLSLottieAnimationView.setTag(null);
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
                this.I |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.I |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.I |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.I |= 8;
            }
            return true;
        }
        if (i2 != 4) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.imPdp.viewmodels.z) obj);
        return true;
    }

    public final void Z(in.swiggy.android.imPdp.viewmodels.z zVar) {
        this.D = zVar;
        synchronized (this) {
            this.I |= 32;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0191  */
    /* JADX WARN: Code duplicated, block: B:105:0x019c  */
    /* JADX WARN: Code duplicated, block: B:107:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:110:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:112:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:114:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:116:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:117:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x007d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0080  */
    /* JADX WARN: Code duplicated, block: B:40:0x0086  */
    /* JADX WARN: Code duplicated, block: B:41:0x0089  */
    /* JADX WARN: Code duplicated, block: B:43:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x008e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0092  */
    /* JADX WARN: Code duplicated, block: B:49:0x009d  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00af  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:76:0x0102  */
    /* JADX WARN: Code duplicated, block: B:78:0x0109  */
    /* JADX WARN: Code duplicated, block: B:81:0x0112 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0114  */
    /* JADX WARN: Code duplicated, block: B:83:0x0117  */
    /* JADX WARN: Code duplicated, block: B:86:0x011e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0128  */
    /* JADX WARN: Code duplicated, block: B:88:0x012e  */
    /* JADX WARN: Code duplicated, block: B:93:0x014d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0162  */
    /* JADX WARN: Code duplicated, block: B:99:0x0186  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        boolean z;
        o oVar;
        o oVar2;
        in.swiggy.android.widget.instamart.item.kit.helpers.m mVar;
        in.swiggy.dls.im.componentkit.models.k kVar;
        o oVar3;
        String str;
        Drawable drawableQ;
        Drawable drawableQ2;
        Drawable drawableQ3;
        TrackableObservableBoolean trackableObservableBoolean;
        DLSLottieAnimationView dLSLottieAnimationView;
        in.swiggy.android.dls.c cVar;
        io.reactivex.disposables.b bVarA;
        o oVar4;
        long j6;
        boolean z2;
        ObservableField observableField;
        in.swiggy.android.widget.instamart.item.kit.helpers.d dVar;
        in.swiggy.dls.im.componentkit.models.k kVarC;
        TrackableObservableField trackableObservableField;
        ObservableBoolean observableBoolean;
        int i2;
        int i3;
        FrameLayout frameLayout;
        Context context;
        int i4;
        long j7;
        synchronized (this) {
            j2 = this.I;
            this.I = 0L;
        }
        in.swiggy.android.imPdp.viewmodels.z zVar = this.D;
        long j8 = 97;
        if ((127 & j2) != 0) {
            if ((j2 & 96) == 0 || zVar == null) {
                j4 = 120;
                oVar2 = null;
                oVar4 = null;
                oVar3 = null;
            } else {
                oVar2 = this.F;
                if (oVar2 == null) {
                    oVar2 = new o(2);
                    this.F = oVar2;
                }
                oVar2.b = zVar;
                j4 = 120;
                oVar4 = this.G;
                if (oVar4 == null) {
                    oVar4 = new o(0);
                    this.G = oVar4;
                }
                oVar4.b = zVar;
                oVar3 = this.H;
                if (oVar3 == null) {
                    oVar3 = new o(1);
                    this.H = oVar3;
                }
                oVar3.b = zVar;
            }
            if ((j2 & 97) != 0) {
                j5 = 114;
                ObservableField observableField2 = zVar != null ? zVar.f52970a : null;
                R(0, observableField2);
                str = observableField2 != null ? (String) observableField2.e() : null;
                j6 = j2 & 100;
                j3 = 100;
                if (j6 != 0) {
                    if (zVar != null) {
                        observableBoolean = zVar.f52974f;
                    } else {
                        observableBoolean = null;
                    }
                    R(2, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                    } else {
                        z2 = false;
                    }
                    if (j6 != 0) {
                        if (z2) {
                            j7 = 2688;
                        } else {
                            j7 = 5376;
                        }
                        j2 |= j7;
                    }
                    Context context2 = this.E.getContext();
                    if (z2) {
                        i2 = in.swiggy.android.commonsui.ui.h.circle_white_cancel_solid;
                    } else {
                        i2 = in.swiggy.dls.im.componentkit.c.im_ck_overlay_circular_drawable;
                    }
                    drawableQ = com.bumptech.glide.e.q(context2, i2);
                    Context context3 = this.C.getContext();
                    if (z2) {
                        i3 = in.swiggy.android.commonsui.ui.h.circle_white_cancel_solid;
                    } else {
                        i3 = in.swiggy.dls.im.componentkit.c.im_ck_overlay_circular_drawable;
                    }
                    drawableQ2 = com.bumptech.glide.e.q(context3, i3);
                    frameLayout = this.x;
                    if (z2) {
                        context = frameLayout.getContext();
                        i4 = in.swiggy.android.commonsui.ui.h.circle_white_cancel_solid;
                    } else {
                        context = frameLayout.getContext();
                        i4 = in.swiggy.dls.im.componentkit.c.im_ck_overlay_circular_drawable;
                    }
                    drawableQ3 = com.bumptech.glide.e.q(context, i4);
                } else {
                    j8 = 97;
                    z2 = false;
                    drawableQ = null;
                    drawableQ2 = null;
                    drawableQ3 = null;
                }
                if ((122 & j2) != 0) {
                    if (zVar != null) {
                        observableField = zVar.f52973e;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    if (observableField != null) {
                        dVar = (in.swiggy.android.widget.instamart.item.kit.helpers.d) observableField.e();
                    } else {
                        dVar = null;
                    }
                    if ((j2 & j5) != 0) {
                        if (dVar != null) {
                            trackableObservableBoolean = dVar.b;
                            kVarC = dVar.c();
                        } else {
                            trackableObservableBoolean = null;
                            kVarC = null;
                        }
                        R(1, trackableObservableBoolean);
                    } else {
                        trackableObservableBoolean = null;
                        kVarC = null;
                    }
                    if ((j2 & j4) == 0) {
                        z = z2;
                        oVar = oVar4;
                        kVar = kVarC;
                        mVar = null;
                    } else {
                        if (dVar != null) {
                            trackableObservableField = dVar.f74389c;
                        } else {
                            trackableObservableField = null;
                        }
                        R(3, trackableObservableField);
                        if (trackableObservableField != null) {
                            mVar = (in.swiggy.android.widget.instamart.item.kit.helpers.m) trackableObservableField.b;
                            z = z2;
                            oVar = oVar4;
                            kVar = kVarC;
                        } else {
                            z = z2;
                            oVar = oVar4;
                            kVar = kVarC;
                            mVar = null;
                        }
                    }
                } else {
                    z = z2;
                    oVar = oVar4;
                    mVar = null;
                    kVar = null;
                }
                if ((j2 & 96) != 0) {
                    com.facebook.appevents.c.o0(this.w, oVar);
                    com.facebook.appevents.c.o0(this.x, oVar3);
                    com.facebook.appevents.c.o0(this.A, oVar2);
                }
                if ((j2 & j3) != 0) {
                    this.E.setBackground(drawableQ);
                    this.x.setBackground(drawableQ3);
                    com.facebook.appevents.c.z0(this.y, z);
                    com.facebook.appevents.c.z0(this.z, z);
                    com.facebook.appevents.c.z0(this.B, z);
                    this.C.setBackground(drawableQ2);
                }
                if ((j2 & j8) != 0) {
                    com.bumptech.glide.d.y0(this.z, str);
                }
                if ((j2 & j4) != 0) {
                    com.google.android.gms.ads.y.T(this.C, mVar);
                }
                if ((j2 & j5) != 0) {
                    dLSLottieAnimationView = this.C;
                    WeakHashMap weakHashMap = in.swiggy.android.imPdp.i.f52766a;
                    dLSLottieAnimationView.getClass();
                    if (kVar != null) {
                        cVar = kVar.f84234a;
                        if (trackableObservableBoolean == null) {
                            return;
                        }
                        if (!kVar.b) {
                            dLSLottieAnimationView.setVisibility(8);
                            return;
                        }
                        in.swiggy.android.imPdp.i.d(dLSLottieAnimationView);
                        in.swiggy.dls.im.componentkit.utils.c cVar2 = new in.swiggy.dls.im.componentkit.utils.c(dLSLottieAnimationView, false, 4);
                        cVar2.e(-1.0f, cVar);
                        cVar2.d(cVar, trackableObservableBoolean.b);
                        bVarA = in.swiggy.android.commons.utils.p.a(trackableObservableBoolean, new in.swiggy.android.adapters.a(cVar2, kVar, 1));
                        if (dLSLottieAnimationView.isAttachedToWindow()) {
                            dLSLottieAnimationView.addOnAttachStateChangeListener(new in.swiggy.android.adapters.b(dLSLottieAnimationView, dLSLottieAnimationView, bVarA, 1));
                        } else {
                            in.swiggy.android.imPdp.i.d(dLSLottieAnimationView);
                            bVarA.dispose();
                            dLSLottieAnimationView.k();
                            dLSLottieAnimationView.f();
                        }
                        dLSLottieAnimationView.setTag(in.swiggy.android.apputils.v.wishlist_callback_key, bVarA);
                        dLSLottieAnimationView.setTag(in.swiggy.android.apputils.v.wishlist_state_update_key, trackableObservableBoolean);
                        dLSLottieAnimationView.setTag(in.swiggy.android.apputils.v.wishlist_helper_key, cVar2);
                    }
                }
            }
            j5 = 114;
            j6 = j2 & 100;
            j3 = 100;
            if (j6 != 0) {
                if (zVar != null) {
                    observableBoolean = zVar.f52974f;
                } else {
                    observableBoolean = null;
                }
                R(2, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
                if (j6 != 0) {
                    if (z2) {
                        j7 = 5376;
                    } else {
                        j7 = 2688;
                    }
                    j2 |= j7;
                }
                Context context4 = this.E.getContext();
                if (z2) {
                    i2 = in.swiggy.dls.im.componentkit.c.im_ck_overlay_circular_drawable;
                } else {
                    i2 = in.swiggy.android.commonsui.ui.h.circle_white_cancel_solid;
                }
                drawableQ = com.bumptech.glide.e.q(context4, i2);
                Context context5 = this.C.getContext();
                if (z2) {
                    i3 = in.swiggy.dls.im.componentkit.c.im_ck_overlay_circular_drawable;
                } else {
                    i3 = in.swiggy.android.commonsui.ui.h.circle_white_cancel_solid;
                }
                drawableQ2 = com.bumptech.glide.e.q(context5, i3);
                frameLayout = this.x;
                if (z2) {
                    context = frameLayout.getContext();
                    i4 = in.swiggy.dls.im.componentkit.c.im_ck_overlay_circular_drawable;
                } else {
                    context = frameLayout.getContext();
                    i4 = in.swiggy.android.commonsui.ui.h.circle_white_cancel_solid;
                }
                drawableQ3 = com.bumptech.glide.e.q(context, i4);
            } else {
                j8 = 97;
                z2 = false;
                drawableQ = null;
                drawableQ2 = null;
                drawableQ3 = null;
            }
            if ((122 & j2) != 0) {
                if (zVar != null) {
                    observableField = zVar.f52973e;
                } else {
                    observableField = null;
                }
                R(4, observableField);
                if (observableField != null) {
                    dVar = (in.swiggy.android.widget.instamart.item.kit.helpers.d) observableField.e();
                } else {
                    dVar = null;
                }
                if ((j2 & j5) != 0) {
                    if (dVar != null) {
                        trackableObservableBoolean = dVar.b;
                        kVarC = dVar.c();
                    } else {
                        trackableObservableBoolean = null;
                        kVarC = null;
                    }
                    R(1, trackableObservableBoolean);
                } else {
                    trackableObservableBoolean = null;
                    kVarC = null;
                }
                if ((j2 & j4) == 0) {
                    z = z2;
                    oVar = oVar4;
                    kVar = kVarC;
                    mVar = null;
                } else {
                    if (dVar != null) {
                        trackableObservableField = dVar.f74389c;
                    } else {
                        trackableObservableField = null;
                    }
                    R(3, trackableObservableField);
                    if (trackableObservableField != null) {
                        mVar = (in.swiggy.android.widget.instamart.item.kit.helpers.m) trackableObservableField.b;
                        z = z2;
                        oVar = oVar4;
                        kVar = kVarC;
                    } else {
                        z = z2;
                        oVar = oVar4;
                        kVar = kVarC;
                        mVar = null;
                    }
                }
            } else {
                z = z2;
                oVar = oVar4;
                mVar = null;
                kVar = null;
            }
            if ((j2 & 96) != 0) {
                com.facebook.appevents.c.o0(this.w, oVar);
                com.facebook.appevents.c.o0(this.x, oVar3);
                com.facebook.appevents.c.o0(this.A, oVar2);
            }
            if ((j2 & j3) != 0) {
                this.E.setBackground(drawableQ);
                this.x.setBackground(drawableQ3);
                com.facebook.appevents.c.z0(this.y, z);
                com.facebook.appevents.c.z0(this.z, z);
                com.facebook.appevents.c.z0(this.B, z);
                this.C.setBackground(drawableQ2);
            }
            if ((j2 & j8) != 0) {
                com.bumptech.glide.d.y0(this.z, str);
            }
            if ((j2 & j4) != 0) {
                com.google.android.gms.ads.y.T(this.C, mVar);
            }
            if ((j2 & j5) != 0) {
                dLSLottieAnimationView = this.C;
                WeakHashMap weakHashMap2 = in.swiggy.android.imPdp.i.f52766a;
                dLSLottieAnimationView.getClass();
                if (kVar != null) {
                    cVar = kVar.f84234a;
                    if (trackableObservableBoolean == null) {
                        return;
                    }
                    if (!kVar.b) {
                        dLSLottieAnimationView.setVisibility(8);
                        return;
                    }
                    in.swiggy.android.imPdp.i.d(dLSLottieAnimationView);
                    in.swiggy.dls.im.componentkit.utils.c cVar3 = new in.swiggy.dls.im.componentkit.utils.c(dLSLottieAnimationView, false, 4);
                    cVar3.e(-1.0f, cVar);
                    cVar3.d(cVar, trackableObservableBoolean.b);
                    bVarA = in.swiggy.android.commons.utils.p.a(trackableObservableBoolean, new in.swiggy.android.adapters.a(cVar3, kVar, 1));
                    if (dLSLottieAnimationView.isAttachedToWindow()) {
                        in.swiggy.android.imPdp.i.d(dLSLottieAnimationView);
                        bVarA.dispose();
                        dLSLottieAnimationView.k();
                        dLSLottieAnimationView.f();
                    } else {
                        dLSLottieAnimationView.addOnAttachStateChangeListener(new in.swiggy.android.adapters.b(dLSLottieAnimationView, dLSLottieAnimationView, bVarA, 1));
                    }
                    dLSLottieAnimationView.setTag(in.swiggy.android.apputils.v.wishlist_callback_key, bVarA);
                    dLSLottieAnimationView.setTag(in.swiggy.android.apputils.v.wishlist_state_update_key, trackableObservableBoolean);
                    dLSLottieAnimationView.setTag(in.swiggy.android.apputils.v.wishlist_helper_key, cVar3);
                }
            }
        }
        j3 = 100;
        j8 = 97;
        j4 = 120;
        j5 = 114;
        z = false;
        oVar = null;
        oVar2 = null;
        mVar = null;
        kVar = null;
        oVar3 = null;
        str = null;
        drawableQ = null;
        drawableQ2 = null;
        drawableQ3 = null;
        trackableObservableBoolean = null;
        if ((j2 & 96) != 0) {
            com.facebook.appevents.c.o0(this.w, oVar);
            com.facebook.appevents.c.o0(this.x, oVar3);
            com.facebook.appevents.c.o0(this.A, oVar2);
        }
        if ((j2 & j3) != 0) {
            this.E.setBackground(drawableQ);
            this.x.setBackground(drawableQ3);
            com.facebook.appevents.c.z0(this.y, z);
            com.facebook.appevents.c.z0(this.z, z);
            com.facebook.appevents.c.z0(this.B, z);
            this.C.setBackground(drawableQ2);
        }
        if ((j2 & j8) != 0) {
            com.bumptech.glide.d.y0(this.z, str);
        }
        if ((j2 & j4) != 0) {
            com.google.android.gms.ads.y.T(this.C, mVar);
        }
        if ((j2 & j5) != 0) {
            dLSLottieAnimationView = this.C;
            WeakHashMap weakHashMap3 = in.swiggy.android.imPdp.i.f52766a;
            dLSLottieAnimationView.getClass();
            if (kVar != null) {
                cVar = kVar.f84234a;
                if (trackableObservableBoolean == null) {
                    return;
                }
                if (!kVar.b) {
                    dLSLottieAnimationView.setVisibility(8);
                    return;
                }
                in.swiggy.android.imPdp.i.d(dLSLottieAnimationView);
                in.swiggy.dls.im.componentkit.utils.c cVar4 = new in.swiggy.dls.im.componentkit.utils.c(dLSLottieAnimationView, false, 4);
                cVar4.e(-1.0f, cVar);
                cVar4.d(cVar, trackableObservableBoolean.b);
                bVarA = in.swiggy.android.commons.utils.p.a(trackableObservableBoolean, new in.swiggy.android.adapters.a(cVar4, kVar, 1));
                if (dLSLottieAnimationView.isAttachedToWindow()) {
                    in.swiggy.android.imPdp.i.d(dLSLottieAnimationView);
                    bVarA.dispose();
                    dLSLottieAnimationView.k();
                    dLSLottieAnimationView.f();
                } else {
                    dLSLottieAnimationView.addOnAttachStateChangeListener(new in.swiggy.android.adapters.b(dLSLottieAnimationView, dLSLottieAnimationView, bVarA, 1));
                }
                dLSLottieAnimationView.setTag(in.swiggy.android.apputils.v.wishlist_callback_key, bVarA);
                dLSLottieAnimationView.setTag(in.swiggy.android.apputils.v.wishlist_state_update_key, trackableObservableBoolean);
                dLSLottieAnimationView.setTag(in.swiggy.android.apputils.v.wishlist_helper_key, cVar4);
            }
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.I != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.I = 64L;
        }
        C();
    }
}
