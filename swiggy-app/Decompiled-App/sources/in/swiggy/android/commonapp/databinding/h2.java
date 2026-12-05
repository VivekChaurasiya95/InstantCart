package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.im.componentkit.croutons.cart.gifting.GiftingCartCrouton;

/* JADX INFO: loaded from: classes4.dex */
public final class h2 extends androidx.databinding.z {
    public static final SparseIntArray F;
    public final DlsTextView A;
    public final View B;
    public in.swiggy.android.giftingCart.crouton.b C;
    public final ConstraintLayout D;
    public long E;
    public final View w;
    public final GiftingCartCrouton x;
    public final FrameLayout y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.bottomCroutonHeight, 5);
        sparseIntArray.put(in.swiggy.android.commonapp.h.top_shadow, 6);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shadow_view, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, null, F);
        View view2 = (View) objArrX[5];
        GiftingCartCrouton giftingCartCrouton = (GiftingCartCrouton) objArrX[4];
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[0];
        View view3 = (View) objArrX[7];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        View view4 = (View) objArrX[6];
        this.w = view2;
        this.x = giftingCartCrouton;
        this.y = frameLayout;
        this.z = view3;
        this.A = dlsTextView;
        this.B = view4;
        this.E = -1L;
        giftingCartCrouton.setTag(null);
        frameLayout.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[3];
        this.D = constraintLayout;
        constraintLayout.setTag(null);
        frameLayout2.setTag(null);
        dlsTextView.setTag(null);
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
                this.E |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 8;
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
            this.E |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.C = (in.swiggy.android.giftingCart.crouton.b) obj;
        synchronized (this) {
            this.E |= 32;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    /* JADX WARN: Code duplicated, block: B:25:0x004e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0083  */
    /* JADX WARN: Code duplicated, block: B:46:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x008f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x009c  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:81:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:84:0x0105  */
    /* JADX WARN: Code duplicated, block: B:87:0x0110  */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        in.swiggy.dls.im.componentkit.croutons.cart.gifting.c cVar;
        boolean z;
        in.swiggy.android.fragments.scenesOnboarding.c cVar2;
        boolean z2;
        in.swiggy.dls.im.componentkit.croutons.cart.gifting.b bVar;
        String str;
        in.swiggy.dls.im.componentkit.croutons.cart.gifting.c cVar3;
        in.swiggy.android.imCart.crouton.c cVar4;
        ObservableBoolean observableBoolean;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.giftingCart.crouton.b bVar2 = this.C;
        long j4 = 98;
        if ((127 & j2) != 0) {
            if ((j2 & 97) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean2 = bVar2 != null ? bVar2.f51637f : null;
                R(0, observableBoolean2);
                if (observableBoolean2 != null) {
                    z2 = observableBoolean2.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & 100) == 0) {
                cVar3 = null;
            } else {
                ObservableField observableField2 = bVar2 != null ? bVar2.f51638g : null;
                R(2, observableField2);
                if (observableField2 != null) {
                    cVar3 = (in.swiggy.dls.im.componentkit.croutons.cart.gifting.c) observableField2.e();
                } else {
                    cVar3 = null;
                }
            }
            cVar2 = ((j2 & 96) == 0 || bVar2 == null) ? null : bVar2.f51640i;
            if ((j2 & 104) != 0) {
                j3 = 112;
                ObservableField observableField3 = bVar2 != null ? bVar2.f51639h : null;
                R(3, observableField3);
                bVar = observableField3 != null ? (in.swiggy.dls.im.componentkit.croutons.cart.gifting.b) observableField3.e() : null;
                if ((j2 & 114) != 0) {
                    if (bVar2 != null) {
                        cVar4 = bVar2.f51636e;
                    } else {
                        cVar4 = null;
                    }
                    if ((j2 & 98) != 0) {
                        if (cVar4 != null) {
                            observableField = cVar4.b;
                        } else {
                            observableField = null;
                        }
                        j4 = 98;
                        R(1, observableField);
                        str = observableField != null ? (String) observableField.e() : null;
                        if ((j2 & j3) == 0) {
                            cVar = cVar3;
                            z = false;
                        } else {
                            if (cVar4 != null) {
                                observableBoolean = cVar4.f52048a;
                            } else {
                                observableBoolean = null;
                            }
                            R(4, observableBoolean);
                            if (observableBoolean != null) {
                                in.swiggy.dls.im.componentkit.croutons.cart.gifting.c cVar5 = cVar3;
                                z = observableBoolean.b;
                                cVar = cVar5;
                            } else {
                                cVar = cVar3;
                                z = false;
                            }
                        }
                    } else {
                        j4 = 98;
                    }
                    if ((j2 & j3) == 0) {
                        cVar = cVar3;
                        z = false;
                    } else {
                        if (cVar4 != null) {
                            observableBoolean = cVar4.f52048a;
                        } else {
                            observableBoolean = null;
                        }
                        R(4, observableBoolean);
                        if (observableBoolean != null) {
                            in.swiggy.dls.im.componentkit.croutons.cart.gifting.c cVar6 = cVar3;
                            z = observableBoolean.b;
                            cVar = cVar6;
                        } else {
                            cVar = cVar3;
                            z = false;
                        }
                    }
                } else {
                    cVar = cVar3;
                    z = false;
                }
                if ((j2 & 96) != 0) {
                    this.x.setCartClickListener(cVar2);
                }
                if ((j2 & 104) != 0) {
                    this.x.setDataModel(bVar);
                }
                if ((j2 & 100) != 0) {
                    this.x.setLatestItemData(cVar);
                }
                if ((j2 & j3) != 0) {
                    in.swiggy.android.commonapp.bindingadapters.c.m0(this.y, z);
                }
                if ((j2 & 97) != 0) {
                    com.facebook.appevents.c.z0(this.D, z2);
                }
                if ((j2 & j4) != 0) {
                    com.bumptech.glide.d.y0(this.A, str);
                }
            }
            j3 = 112;
            if ((j2 & 114) != 0) {
                if (bVar2 != null) {
                    cVar4 = bVar2.f51636e;
                } else {
                    cVar4 = null;
                }
                if ((j2 & 98) != 0) {
                    if (cVar4 != null) {
                        observableField = cVar4.b;
                    } else {
                        observableField = null;
                    }
                    j4 = 98;
                    R(1, observableField);
                    if (observableField != null) {
                    }
                    if ((j2 & j3) == 0) {
                        cVar = cVar3;
                        z = false;
                    } else {
                        if (cVar4 != null) {
                            observableBoolean = cVar4.f52048a;
                        } else {
                            observableBoolean = null;
                        }
                        R(4, observableBoolean);
                        if (observableBoolean != null) {
                            in.swiggy.dls.im.componentkit.croutons.cart.gifting.c cVar7 = cVar3;
                            z = observableBoolean.b;
                            cVar = cVar7;
                        } else {
                            cVar = cVar3;
                            z = false;
                        }
                    }
                } else {
                    j4 = 98;
                }
                if ((j2 & j3) == 0) {
                    cVar = cVar3;
                    z = false;
                } else {
                    if (cVar4 != null) {
                        observableBoolean = cVar4.f52048a;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        in.swiggy.dls.im.componentkit.croutons.cart.gifting.c cVar8 = cVar3;
                        z = observableBoolean.b;
                        cVar = cVar8;
                    } else {
                        cVar = cVar3;
                        z = false;
                    }
                }
            } else {
                cVar = cVar3;
                z = false;
            }
            if ((j2 & 96) != 0) {
                this.x.setCartClickListener(cVar2);
            }
            if ((j2 & 104) != 0) {
                this.x.setDataModel(bVar);
            }
            if ((j2 & 100) != 0) {
                this.x.setLatestItemData(cVar);
            }
            if ((j2 & j3) != 0) {
                in.swiggy.android.commonapp.bindingadapters.c.m0(this.y, z);
            }
            if ((j2 & 97) != 0) {
                com.facebook.appevents.c.z0(this.D, z2);
            }
            if ((j2 & j4) != 0) {
                com.bumptech.glide.d.y0(this.A, str);
            }
        }
        j3 = 112;
        cVar = null;
        z = false;
        cVar2 = null;
        z2 = false;
        bVar = null;
        str = null;
        if ((j2 & 96) != 0) {
            this.x.setCartClickListener(cVar2);
        }
        if ((j2 & 104) != 0) {
            this.x.setDataModel(bVar);
        }
        if ((j2 & 100) != 0) {
            this.x.setLatestItemData(cVar);
        }
        if ((j2 & j3) != 0) {
            in.swiggy.android.commonapp.bindingadapters.c.m0(this.y, z);
        }
        if ((j2 & 97) != 0) {
            com.facebook.appevents.c.z0(this.D, z2);
        }
        if ((j2 & j4) != 0) {
            com.bumptech.glide.d.y0(this.A, str);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 64L;
        }
        C();
    }
}
