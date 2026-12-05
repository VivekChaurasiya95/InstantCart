package in.swiggy.android.widget.restaurant.commons.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.ImageChicletCard;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class p extends z {
    public static final androidx.work.impl.model.z K;
    public static final SparseIntArray L;
    public final DlsTextView A;
    public final DlsTextView B;
    public final AppCompatImageView C;
    public final r D;
    public final ImageChicletCard E;
    public final View F;
    public final DlsTextView G;
    public final View H;
    public in.swiggy.android.widget.restaurant.commons.k I;
    public long J;
    public final AppCompatImageView w;
    public final AppCompatImageView x;
    public final ConstraintLayout y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(12);
        K = zVar;
        zVar.Q(0, new String[]{"search_restaurant_rating_v4"}, new int[]{10}, new int[]{in.swiggy.android.widget.restaurant.commons.f.search_restaurant_rating_v4});
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.widget.restaurant.commons.e.spacer, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = z.x(gVar, view, 12, K, L);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[6];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[7];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[9];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[8];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[4];
        r rVar = (r) objArrX[10];
        ImageChicletCard imageChicletCard = (ImageChicletCard) objArrX[1];
        View view2 = (View) objArrX[11];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[5];
        View view3 = (View) objArrX[3];
        this.w = appCompatImageView;
        this.x = appCompatImageView2;
        this.y = constraintLayout;
        this.z = dlsTextView;
        this.A = dlsTextView2;
        this.B = dlsTextView3;
        this.C = appCompatImageView3;
        this.D = rVar;
        this.E = imageChicletCard;
        this.F = view2;
        this.G = dlsTextView4;
        this.H = view3;
        this.J = -1L;
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        appCompatImageView3.setTag(null);
        if (rVar != null) {
            rVar.f10148k = this;
        }
        imageChicletCard.setTag(null);
        dlsTextView4.setTag(null);
        view3.setTag(null);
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
                this.J |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 16;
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
            this.J |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.D.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.widget.restaurant.commons.k) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.restaurant.commons.k kVar) {
        this.I = kVar;
        synchronized (this) {
            this.J |= 64;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:56:0x0105  */
    /* JADX WARN: Code duplicated, block: B:57:0x0108  */
    /* JADX WARN: Code duplicated, block: B:61:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0113  */
    /* JADX WARN: Code duplicated, block: B:64:0x0119  */
    /* JADX WARN: Code duplicated, block: B:67:0x0120  */
    /* JADX WARN: Code duplicated, block: B:68:0x0127  */
    /* JADX WARN: Code duplicated, block: B:72:0x0130 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x0132  */
    /* JADX WARN: Code duplicated, block: B:74:0x0135  */
    /* JADX WARN: Code duplicated, block: B:77:0x013c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0154  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        float f2;
        float f3;
        long j7;
        boolean z;
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.e eVar;
        String str;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Function0 function0;
        String str2;
        String strB;
        String str3;
        in.swiggy.android.widget.restaurant.commons.commons.b bVar;
        boolean z6;
        int i2;
        boolean z7;
        String str4;
        boolean z8;
        in.swiggy.android.widget.restaurant.commons.commons.b bVar2;
        Function0 function1;
        String str5;
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.e eVar2;
        String str6;
        boolean z9;
        long j8;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        String str7;
        ObservableInt observableInt;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        in.swiggy.android.widget.restaurant.commons.commons.b bVar3;
        boolean z14;
        Restaurant restaurant;
        boolean z15;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        in.swiggy.android.widget.restaurant.commons.k kVar = this.I;
        long j9 = 253 & j2;
        float dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j9 != 0) {
            if ((j2 & 193) == 0) {
                z4 = false;
            } else {
                ObservableBoolean observableBoolean2 = kVar != null ? kVar.x : null;
                R(0, observableBoolean2);
                if (observableBoolean2 != null) {
                    z4 = observableBoolean2.b;
                } else {
                    z4 = false;
                }
            }
            long j10 = j2 & 192;
            if (j10 != 0) {
                if (kVar != null) {
                    z14 = kVar.a0;
                    z5 = kVar.b0;
                    j3 = 224;
                    function1 = kVar.b;
                    float f4 = kVar.Y;
                    j4 = 208;
                    str6 = kVar.f77218m;
                    restaurant = kVar.f77207a;
                    j5 = 200;
                    str3 = kVar.t;
                    z9 = kVar.U;
                    j6 = 196;
                    z15 = kVar.f0;
                    z6 = kVar.c0;
                    eVar2 = (in.swiggy.dls.componentkit.nuggets.imagechicletcard.e) kVar.v0.getF87262a();
                    bVar3 = kVar.T;
                    dimension = f4;
                } else {
                    j3 = 224;
                    j4 = 208;
                    j5 = 200;
                    j6 = 196;
                    bVar3 = null;
                    z14 = false;
                    z5 = false;
                    function1 = null;
                    eVar2 = null;
                    str6 = null;
                    restaurant = null;
                    str3 = null;
                    z9 = false;
                    z15 = false;
                    z6 = false;
                }
                if (j10 != 0) {
                    j2 |= z15 ? 512L : 256L;
                }
                dimension = this.y.getResources().getDimension(z15 ? in.swiggy.android.dls.h.spacing_small : in.swiggy.android.dls.h.spacing_medium);
                if (restaurant != null) {
                    String strH = restaurant.h();
                    strB = restaurant.b();
                    str5 = strH;
                } else {
                    str5 = null;
                    strB = null;
                }
                z3 = z14;
                bVar2 = bVar3;
                j2 = j2;
            } else {
                j3 = 224;
                j4 = 208;
                j5 = 200;
                j6 = 196;
                dimension = 0.0f;
                bVar2 = null;
                z3 = false;
                z5 = false;
                function1 = null;
                str5 = null;
                eVar2 = null;
                str6 = null;
                strB = null;
                str3 = null;
                z9 = false;
                z6 = false;
            }
            if ((j2 & j6) != 0) {
                j8 = j2;
                ObservableBoolean observableBoolean3 = kVar != null ? kVar.k0 : null;
                R(2, observableBoolean3);
                z10 = observableBoolean3 != null ? observableBoolean3.b : false;
                if ((j8 & j5) != 0) {
                    if (kVar != null) {
                        observableBoolean = kVar.n0;
                    } else {
                        observableBoolean = null;
                    }
                    z11 = z10;
                    R(3, observableBoolean);
                    z12 = observableBoolean != null ? observableBoolean.b : false;
                    if ((j8 & j4) != 0) {
                        if (kVar != null) {
                            observableField = kVar.m0;
                        } else {
                            observableField = null;
                        }
                        z13 = z12;
                        R(4, observableField);
                        str7 = observableField != null ? (String) observableField.e() : null;
                        if ((j8 & j3) == 0) {
                            boolean z16 = z9;
                            bVar = bVar2;
                            z2 = z16;
                            str = str6;
                            z7 = z11;
                            z = z13;
                            str2 = str5;
                            f3 = dimension;
                            j7 = j8;
                            str4 = str7;
                            eVar = eVar2;
                            function0 = function1;
                            f2 = dimension;
                            i2 = 0;
                        } else {
                            if (kVar != null) {
                                observableInt = kVar.o0;
                            } else {
                                observableInt = null;
                            }
                            R(5, observableInt);
                            if (observableInt != null) {
                                boolean z17 = z9;
                                bVar = bVar2;
                                z2 = z17;
                                str = str6;
                                z7 = z11;
                                str2 = str5;
                                f3 = dimension;
                                j7 = j8;
                                str4 = str7;
                                eVar = eVar2;
                                function0 = function1;
                                f2 = dimension;
                                i2 = observableInt.b;
                                z = z13;
                            } else {
                                boolean z18 = z9;
                                bVar = bVar2;
                                z2 = z18;
                                str = str6;
                                z7 = z11;
                                z = z13;
                                str2 = str5;
                                f3 = dimension;
                                j7 = j8;
                                str4 = str7;
                                eVar = eVar2;
                                function0 = function1;
                                f2 = dimension;
                                i2 = 0;
                            }
                        }
                    } else {
                        z13 = z12;
                    }
                    if ((j8 & j3) == 0) {
                        boolean z19 = z9;
                        bVar = bVar2;
                        z2 = z19;
                        str = str6;
                        z7 = z11;
                        z = z13;
                        str2 = str5;
                        f3 = dimension;
                        j7 = j8;
                        str4 = str7;
                        eVar = eVar2;
                        function0 = function1;
                        f2 = dimension;
                        i2 = 0;
                    } else {
                        if (kVar != null) {
                            observableInt = kVar.o0;
                        } else {
                            observableInt = null;
                        }
                        R(5, observableInt);
                        if (observableInt != null) {
                            boolean z110 = z9;
                            bVar = bVar2;
                            z2 = z110;
                            str = str6;
                            z7 = z11;
                            str2 = str5;
                            f3 = dimension;
                            j7 = j8;
                            str4 = str7;
                            eVar = eVar2;
                            function0 = function1;
                            f2 = dimension;
                            i2 = observableInt.b;
                            z = z13;
                        } else {
                            boolean z111 = z9;
                            bVar = bVar2;
                            z2 = z111;
                            str = str6;
                            z7 = z11;
                            z = z13;
                            str2 = str5;
                            f3 = dimension;
                            j7 = j8;
                            str4 = str7;
                            eVar = eVar2;
                            function0 = function1;
                            f2 = dimension;
                            i2 = 0;
                        }
                    }
                } else {
                    z11 = z10;
                }
                if ((j8 & j4) != 0) {
                    if (kVar != null) {
                        observableField = kVar.m0;
                    } else {
                        observableField = null;
                    }
                    z13 = z12;
                    R(4, observableField);
                    if (observableField != null) {
                    }
                    if ((j8 & j3) == 0) {
                        boolean z112 = z9;
                        bVar = bVar2;
                        z2 = z112;
                        str = str6;
                        z7 = z11;
                        z = z13;
                        str2 = str5;
                        f3 = dimension;
                        j7 = j8;
                        str4 = str7;
                        eVar = eVar2;
                        function0 = function1;
                        f2 = dimension;
                        i2 = 0;
                    } else {
                        if (kVar != null) {
                            observableInt = kVar.o0;
                        } else {
                            observableInt = null;
                        }
                        R(5, observableInt);
                        if (observableInt != null) {
                            boolean z113 = z9;
                            bVar = bVar2;
                            z2 = z113;
                            str = str6;
                            z7 = z11;
                            str2 = str5;
                            f3 = dimension;
                            j7 = j8;
                            str4 = str7;
                            eVar = eVar2;
                            function0 = function1;
                            f2 = dimension;
                            i2 = observableInt.b;
                            z = z13;
                        } else {
                            boolean z114 = z9;
                            bVar = bVar2;
                            z2 = z114;
                            str = str6;
                            z7 = z11;
                            z = z13;
                            str2 = str5;
                            f3 = dimension;
                            j7 = j8;
                            str4 = str7;
                            eVar = eVar2;
                            function0 = function1;
                            f2 = dimension;
                            i2 = 0;
                        }
                    }
                } else {
                    z13 = z12;
                }
                if ((j8 & j3) == 0) {
                    boolean z115 = z9;
                    bVar = bVar2;
                    z2 = z115;
                    str = str6;
                    z7 = z11;
                    z = z13;
                    str2 = str5;
                    f3 = dimension;
                    j7 = j8;
                    str4 = str7;
                    eVar = eVar2;
                    function0 = function1;
                    f2 = dimension;
                    i2 = 0;
                } else {
                    if (kVar != null) {
                        observableInt = kVar.o0;
                    } else {
                        observableInt = null;
                    }
                    R(5, observableInt);
                    if (observableInt != null) {
                        boolean z116 = z9;
                        bVar = bVar2;
                        z2 = z116;
                        str = str6;
                        z7 = z11;
                        str2 = str5;
                        f3 = dimension;
                        j7 = j8;
                        str4 = str7;
                        eVar = eVar2;
                        function0 = function1;
                        f2 = dimension;
                        i2 = observableInt.b;
                        z = z13;
                    } else {
                        boolean z117 = z9;
                        bVar = bVar2;
                        z2 = z117;
                        str = str6;
                        z7 = z11;
                        z = z13;
                        str2 = str5;
                        f3 = dimension;
                        j7 = j8;
                        str4 = str7;
                        eVar = eVar2;
                        function0 = function1;
                        f2 = dimension;
                        i2 = 0;
                    }
                }
            } else {
                j8 = j2;
            }
            if ((j8 & j5) != 0) {
                if (kVar != null) {
                    observableBoolean = kVar.n0;
                } else {
                    observableBoolean = null;
                }
                z11 = z10;
                R(3, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j8 & j4) != 0) {
                    if (kVar != null) {
                        observableField = kVar.m0;
                    } else {
                        observableField = null;
                    }
                    z13 = z12;
                    R(4, observableField);
                    if (observableField != null) {
                    }
                    if ((j8 & j3) == 0) {
                        boolean z118 = z9;
                        bVar = bVar2;
                        z2 = z118;
                        str = str6;
                        z7 = z11;
                        z = z13;
                        str2 = str5;
                        f3 = dimension;
                        j7 = j8;
                        str4 = str7;
                        eVar = eVar2;
                        function0 = function1;
                        f2 = dimension;
                        i2 = 0;
                    } else {
                        if (kVar != null) {
                            observableInt = kVar.o0;
                        } else {
                            observableInt = null;
                        }
                        R(5, observableInt);
                        if (observableInt != null) {
                            boolean z119 = z9;
                            bVar = bVar2;
                            z2 = z119;
                            str = str6;
                            z7 = z11;
                            str2 = str5;
                            f3 = dimension;
                            j7 = j8;
                            str4 = str7;
                            eVar = eVar2;
                            function0 = function1;
                            f2 = dimension;
                            i2 = observableInt.b;
                            z = z13;
                        } else {
                            boolean z1110 = z9;
                            bVar = bVar2;
                            z2 = z1110;
                            str = str6;
                            z7 = z11;
                            z = z13;
                            str2 = str5;
                            f3 = dimension;
                            j7 = j8;
                            str4 = str7;
                            eVar = eVar2;
                            function0 = function1;
                            f2 = dimension;
                            i2 = 0;
                        }
                    }
                } else {
                    z13 = z12;
                }
                if ((j8 & j3) == 0) {
                    boolean z1111 = z9;
                    bVar = bVar2;
                    z2 = z1111;
                    str = str6;
                    z7 = z11;
                    z = z13;
                    str2 = str5;
                    f3 = dimension;
                    j7 = j8;
                    str4 = str7;
                    eVar = eVar2;
                    function0 = function1;
                    f2 = dimension;
                    i2 = 0;
                } else {
                    if (kVar != null) {
                        observableInt = kVar.o0;
                    } else {
                        observableInt = null;
                    }
                    R(5, observableInt);
                    if (observableInt != null) {
                        boolean z1112 = z9;
                        bVar = bVar2;
                        z2 = z1112;
                        str = str6;
                        z7 = z11;
                        str2 = str5;
                        f3 = dimension;
                        j7 = j8;
                        str4 = str7;
                        eVar = eVar2;
                        function0 = function1;
                        f2 = dimension;
                        i2 = observableInt.b;
                        z = z13;
                    } else {
                        boolean z1113 = z9;
                        bVar = bVar2;
                        z2 = z1113;
                        str = str6;
                        z7 = z11;
                        z = z13;
                        str2 = str5;
                        f3 = dimension;
                        j7 = j8;
                        str4 = str7;
                        eVar = eVar2;
                        function0 = function1;
                        f2 = dimension;
                        i2 = 0;
                    }
                }
            } else {
                z11 = z10;
            }
            if ((j8 & j4) != 0) {
                if (kVar != null) {
                    observableField = kVar.m0;
                } else {
                    observableField = null;
                }
                z13 = z12;
                R(4, observableField);
                if (observableField != null) {
                }
                if ((j8 & j3) == 0) {
                    boolean z1114 = z9;
                    bVar = bVar2;
                    z2 = z1114;
                    str = str6;
                    z7 = z11;
                    z = z13;
                    str2 = str5;
                    f3 = dimension;
                    j7 = j8;
                    str4 = str7;
                    eVar = eVar2;
                    function0 = function1;
                    f2 = dimension;
                    i2 = 0;
                } else {
                    if (kVar != null) {
                        observableInt = kVar.o0;
                    } else {
                        observableInt = null;
                    }
                    R(5, observableInt);
                    if (observableInt != null) {
                        boolean z1115 = z9;
                        bVar = bVar2;
                        z2 = z1115;
                        str = str6;
                        z7 = z11;
                        str2 = str5;
                        f3 = dimension;
                        j7 = j8;
                        str4 = str7;
                        eVar = eVar2;
                        function0 = function1;
                        f2 = dimension;
                        i2 = observableInt.b;
                        z = z13;
                    } else {
                        boolean z1116 = z9;
                        bVar = bVar2;
                        z2 = z1116;
                        str = str6;
                        z7 = z11;
                        z = z13;
                        str2 = str5;
                        f3 = dimension;
                        j7 = j8;
                        str4 = str7;
                        eVar = eVar2;
                        function0 = function1;
                        f2 = dimension;
                        i2 = 0;
                    }
                }
            } else {
                z13 = z12;
            }
            if ((j8 & j3) == 0) {
                boolean z1117 = z9;
                bVar = bVar2;
                z2 = z1117;
                str = str6;
                z7 = z11;
                z = z13;
                str2 = str5;
                f3 = dimension;
                j7 = j8;
                str4 = str7;
                eVar = eVar2;
                function0 = function1;
                f2 = dimension;
                i2 = 0;
            } else {
                if (kVar != null) {
                    observableInt = kVar.o0;
                } else {
                    observableInt = null;
                }
                R(5, observableInt);
                if (observableInt != null) {
                    boolean z1118 = z9;
                    bVar = bVar2;
                    z2 = z1118;
                    str = str6;
                    z7 = z11;
                    str2 = str5;
                    f3 = dimension;
                    j7 = j8;
                    str4 = str7;
                    eVar = eVar2;
                    function0 = function1;
                    f2 = dimension;
                    i2 = observableInt.b;
                    z = z13;
                } else {
                    boolean z1119 = z9;
                    bVar = bVar2;
                    z2 = z1119;
                    str = str6;
                    z7 = z11;
                    z = z13;
                    str2 = str5;
                    f3 = dimension;
                    j7 = j8;
                    str4 = str7;
                    eVar = eVar2;
                    function0 = function1;
                    f2 = dimension;
                    i2 = 0;
                }
            }
        } else {
            j3 = 224;
            j4 = 208;
            j5 = 200;
            j6 = 196;
            f2 = 0.0f;
            f3 = 0.0f;
            j7 = j2;
            z = false;
            eVar = null;
            str = null;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            function0 = null;
            str2 = null;
            strB = null;
            str3 = null;
            bVar = null;
            z6 = false;
            i2 = 0;
            z7 = false;
            str4 = null;
        }
        if ((j7 & 192) != 0) {
            z8 = z;
            com.facebook.appevents.c.z0(this.w, z2);
            com.google.android.play.core.splitinstall.l.K(this.x, str3, BucketKey$BucketKeyValue.PASSIVE);
            v.A(this.y, f2);
            androidx.transition.h.S(this.y, Haptic.Weak, function0);
            com.bumptech.glide.d.y0(this.z, strB);
            com.facebook.appevents.c.z0(this.z, z3);
            com.facebook.appevents.c.z0(this.A, z5);
            com.bumptech.glide.d.y0(this.A, str2);
            com.facebook.appevents.c.z0(this.B, z6);
            kotlin.jvm.internal.m.j0(this.D.f10142e, f3);
            this.D.Z(bVar);
            this.E.setDataModel(eVar);
            in.swiggy.android.notificationkit.processors.b.j(this.G, str);
            if (z.p >= 4) {
                this.G.setContentDescription(str);
            }
        } else {
            z8 = z;
        }
        if ((j7 & 193) != 0) {
            com.facebook.appevents.c.z0(this.x, z4);
        }
        if ((j7 & j5) != 0) {
            com.facebook.appevents.c.z0(this.C, z8);
        }
        if ((j7 & j4) != 0) {
            com.google.android.play.core.splitinstall.l.K(this.C, str4, BucketKey$BucketKeyValue.PASSIVE);
        }
        if ((j7 & j6) != 0) {
            this.E.setFavorite(z7);
        }
        if ((j7 & j3) != 0) {
            com.facebook.appevents.c.k0(this.H, i2);
        }
        this.D.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.J != 0) {
                    return true;
                }
                return this.D.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.J = 128L;
        }
        this.D.t();
        C();
    }
}
