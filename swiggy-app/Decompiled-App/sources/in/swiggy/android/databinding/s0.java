package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commonsui.utils.TrackableObservableBoolean;
import in.swiggy.android.commonsui.utils.TrackableObservableField;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class s0 extends androidx.databinding.z {
    public static final SparseIntArray E;
    public in.swiggy.android.fragments.quickoverlay.v A;
    public final ConstraintLayout B;
    public r0 C;
    public long D;
    public final DlsIcon w;
    public final AppCompatImageView x;
    public final DlsTextView y;
    public final DLSLottieAnimationView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.back_icon, 4);
        sparseIntArray.put(in.swiggy.android.s.rhs_ctas, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, E);
        DlsIcon dlsIcon = (DlsIcon) objArrX[4];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[2];
        this.w = dlsIcon;
        this.x = appCompatImageView;
        this.y = dlsTextView;
        this.z = dLSLottieAnimationView;
        this.D = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.B = constraintLayout;
        constraintLayout.setTag(null);
        appCompatImageView.setTag(null);
        dlsTextView.setTag(null);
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
                this.D |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 8;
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
            this.D |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.fragments.quickoverlay.v) obj);
        return true;
    }

    public final void Z(in.swiggy.android.fragments.quickoverlay.v vVar) {
        this.A = vVar;
        synchronized (this) {
            this.D |= 32;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:35:0x005e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:53:0x0098  */
    /* JADX WARN: Code duplicated, block: B:55:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:73:0x00da  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        boolean z;
        in.swiggy.android.widget.instamart.item.kit.helpers.m mVar;
        r0 r0Var;
        in.swiggy.dls.im.componentkit.models.k kVar;
        String str;
        TrackableObservableBoolean trackableObservableBoolean;
        boolean z2;
        in.swiggy.android.widget.instamart.item.kit.helpers.m mVar2;
        in.swiggy.dls.im.componentkit.models.k kVarC;
        dagger.a aVarE4;
        in.swiggy.android.widget.instamart.item.kit.helpers.d dVar;
        TrackableObservableField trackableObservableField;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.fragments.quickoverlay.v vVar = this.A;
        boolean z3 = false;
        Object[] objArr = 0;
        if ((127 & j2) != 0) {
            if ((j2 & 97) != 0) {
                ObservableBoolean observableBoolean = vVar != null ? vVar.C3 : null;
                R(0, observableBoolean);
                z = !(observableBoolean != null ? observableBoolean.b : false);
            } else {
                z = false;
            }
            if ((j2 & 100) != 0) {
                j3 = 96;
                ObservableBoolean observableBoolean2 = vVar != null ? vVar.l2 : null;
                R(2, observableBoolean2);
                if (observableBoolean2 != null) {
                    z2 = observableBoolean2.b;
                }
                if ((j2 & 104) != 0) {
                    if (vVar != null) {
                        observableField = vVar.x2;
                    } else {
                        observableField = null;
                    }
                    j4 = 112;
                    R(3, observableField);
                    str = observableField != null ? (String) observableField.e() : null;
                    if ((114 & j2) != 0) {
                        if (vVar != null) {
                            aVarE4 = vVar.E4();
                        } else {
                            aVarE4 = null;
                        }
                        if (aVarE4 != null) {
                            dVar = (in.swiggy.android.widget.instamart.item.kit.helpers.d) aVarE4.get();
                        } else {
                            dVar = null;
                        }
                        if ((j2 & 98) != 0) {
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
                            mVar2 = null;
                        } else {
                            if (dVar != null) {
                                trackableObservableField = dVar.f74389c;
                            } else {
                                trackableObservableField = null;
                            }
                            R(4, trackableObservableField);
                            if (trackableObservableField != null) {
                                mVar2 = (in.swiggy.android.widget.instamart.item.kit.helpers.m) trackableObservableField.b;
                            } else {
                                mVar2 = null;
                            }
                        }
                    } else {
                        mVar2 = null;
                        trackableObservableBoolean = null;
                        kVarC = null;
                    }
                    if ((j2 & j3) != 0 || vVar == null) {
                        mVar = mVar2;
                        z3 = z2;
                        kVar = kVarC;
                        r0Var = null;
                    } else {
                        r0 r0Var2 = this.C;
                        if (r0Var2 == null) {
                            r0Var2 = new r0(objArr == true ? 1 : 0);
                            this.C = r0Var2;
                        }
                        r0Var2.b = vVar;
                        mVar = mVar2;
                        z3 = z2;
                        r0Var = r0Var2;
                        kVar = kVarC;
                    }
                } else {
                    j4 = 112;
                }
                if ((114 & j2) != 0) {
                    if (vVar != null) {
                        aVarE4 = vVar.E4();
                    } else {
                        aVarE4 = null;
                    }
                    if (aVarE4 != null) {
                        dVar = (in.swiggy.android.widget.instamart.item.kit.helpers.d) aVarE4.get();
                    } else {
                        dVar = null;
                    }
                    if ((j2 & 98) != 0) {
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
                        mVar2 = null;
                    } else {
                        if (dVar != null) {
                            trackableObservableField = dVar.f74389c;
                        } else {
                            trackableObservableField = null;
                        }
                        R(4, trackableObservableField);
                        if (trackableObservableField != null) {
                            mVar2 = (in.swiggy.android.widget.instamart.item.kit.helpers.m) trackableObservableField.b;
                        } else {
                            mVar2 = null;
                        }
                    }
                } else {
                    mVar2 = null;
                    trackableObservableBoolean = null;
                    kVarC = null;
                }
                if ((j2 & j3) != 0) {
                    mVar = mVar2;
                    z3 = z2;
                    kVar = kVarC;
                    r0Var = null;
                } else {
                    mVar = mVar2;
                    z3 = z2;
                    kVar = kVarC;
                    r0Var = null;
                }
            } else {
                j3 = 96;
            }
            z2 = false;
            if ((j2 & 104) != 0) {
                if (vVar != null) {
                    observableField = vVar.x2;
                } else {
                    observableField = null;
                }
                j4 = 112;
                R(3, observableField);
                if (observableField != null) {
                }
                if ((114 & j2) != 0) {
                    if (vVar != null) {
                        aVarE4 = vVar.E4();
                    } else {
                        aVarE4 = null;
                    }
                    if (aVarE4 != null) {
                        dVar = (in.swiggy.android.widget.instamart.item.kit.helpers.d) aVarE4.get();
                    } else {
                        dVar = null;
                    }
                    if ((j2 & 98) != 0) {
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
                        mVar2 = null;
                    } else {
                        if (dVar != null) {
                            trackableObservableField = dVar.f74389c;
                        } else {
                            trackableObservableField = null;
                        }
                        R(4, trackableObservableField);
                        if (trackableObservableField != null) {
                            mVar2 = (in.swiggy.android.widget.instamart.item.kit.helpers.m) trackableObservableField.b;
                        } else {
                            mVar2 = null;
                        }
                    }
                } else {
                    mVar2 = null;
                    trackableObservableBoolean = null;
                    kVarC = null;
                }
                if ((j2 & j3) != 0) {
                    mVar = mVar2;
                    z3 = z2;
                    kVar = kVarC;
                    r0Var = null;
                } else {
                    mVar = mVar2;
                    z3 = z2;
                    kVar = kVarC;
                    r0Var = null;
                }
            } else {
                j4 = 112;
            }
            if ((114 & j2) != 0) {
                if (vVar != null) {
                    aVarE4 = vVar.E4();
                } else {
                    aVarE4 = null;
                }
                if (aVarE4 != null) {
                    dVar = (in.swiggy.android.widget.instamart.item.kit.helpers.d) aVarE4.get();
                } else {
                    dVar = null;
                }
                if ((j2 & 98) != 0) {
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
                    mVar2 = null;
                } else {
                    if (dVar != null) {
                        trackableObservableField = dVar.f74389c;
                    } else {
                        trackableObservableField = null;
                    }
                    R(4, trackableObservableField);
                    if (trackableObservableField != null) {
                        mVar2 = (in.swiggy.android.widget.instamart.item.kit.helpers.m) trackableObservableField.b;
                    } else {
                        mVar2 = null;
                    }
                }
            } else {
                mVar2 = null;
                trackableObservableBoolean = null;
                kVarC = null;
            }
            if ((j2 & j3) != 0) {
                mVar = mVar2;
                z3 = z2;
                kVar = kVarC;
                r0Var = null;
            } else {
                mVar = mVar2;
                z3 = z2;
                kVar = kVarC;
                r0Var = null;
            }
        } else {
            j3 = 96;
            j4 = 112;
            z = false;
            mVar = null;
            r0Var = null;
            kVar = null;
            str = null;
            trackableObservableBoolean = null;
        }
        if ((100 & j2) != 0) {
            com.facebook.appevents.c.z0(this.B, z3);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.o0(this.B, r0Var);
        }
        if ((j2 & 97) != 0) {
            com.facebook.appevents.c.z0(this.x, z);
            com.facebook.appevents.c.z0(this.z, z);
        }
        if ((j2 & 104) != 0) {
            com.bumptech.glide.d.y0(this.y, str);
        }
        if ((j2 & j4) != 0) {
            com.google.android.gms.ads.y.T(this.z, mVar);
        }
        if ((j2 & 98) != 0) {
            coil3.network.g.Z(this.z, kVar, trackableObservableBoolean);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 64L;
        }
        C();
    }
}
