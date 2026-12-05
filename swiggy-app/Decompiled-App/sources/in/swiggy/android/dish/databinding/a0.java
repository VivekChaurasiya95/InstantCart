package in.swiggy.android.dish.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dish.badge.HalfCardDishBadgeSlotProvider$BadgePosition;
import in.swiggy.android.dish.badge.OneColDishBadgeSlotProvider$BadgePosition;
import in.swiggy.dls.componentkit.slot.BadgeSlotView;

/* JADX INFO: loaded from: classes6.dex */
public final class a0 extends androidx.databinding.z {
    public final AppCompatImageView A;
    public final ConstraintLayout B;
    public final AppCompatImageView C;
    public in.swiggy.android.dish.dishviewmodels.n D;
    public in.swiggy.android.dish.badge.h E;
    public in.swiggy.android.dish.badge.f F;
    public long G;
    public final BadgeSlotView w;
    public final BadgeSlotView x;
    public final AppCompatImageView y;
    public final AppCompatImageView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, null);
        BadgeSlotView badgeSlotView = (BadgeSlotView) objArrX[2];
        BadgeSlotView badgeSlotView2 = (BadgeSlotView) objArrX[3];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[4];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[6];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[5];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        AppCompatImageView appCompatImageView4 = (AppCompatImageView) objArrX[1];
        this.w = badgeSlotView;
        this.x = badgeSlotView2;
        this.y = appCompatImageView;
        this.z = appCompatImageView2;
        this.A = appCompatImageView3;
        this.B = constraintLayout;
        this.C = appCompatImageView4;
        this.G = -1L;
        badgeSlotView.setTag(null);
        badgeSlotView2.setTag(null);
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
        appCompatImageView3.setTag(null);
        constraintLayout.setTag(null);
        appCompatImageView4.setTag(null);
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
                this.G |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 8;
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
            this.G |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            c0((in.swiggy.android.dish.dishviewmodels.n) obj);
            return true;
        }
        if (76 == i2) {
            a0((in.swiggy.android.dish.badge.f) obj);
            return true;
        }
        if (19 != i2) {
            return false;
        }
        Z((in.swiggy.android.dish.badge.h) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dish.badge.h hVar) {
        this.E = hVar;
        synchronized (this) {
            this.G |= 128;
        }
        c(19);
        C();
    }

    public final void a0(in.swiggy.android.dish.badge.f fVar) {
        this.F = fVar;
        synchronized (this) {
            this.G |= 64;
        }
        c(76);
        C();
    }

    public final void c0(in.swiggy.android.dish.dishviewmodels.n nVar) {
        this.D = nVar;
        synchronized (this) {
            this.G |= 32;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00df  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:63:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0104  */
    /* JADX WARN: Code duplicated, block: B:66:0x0109  */
    /* JADX WARN: Code duplicated, block: B:69:0x0112  */
    /* JADX WARN: Code duplicated, block: B:70:0x0115  */
    /* JADX WARN: Code duplicated, block: B:74:0x011e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0120  */
    /* JADX WARN: Code duplicated, block: B:77:0x0124  */
    /* JADX WARN: Code duplicated, block: B:80:0x012c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0143  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        float f2;
        float f3;
        Drawable drawable;
        Drawable drawable2;
        String str;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        int i4;
        int i5;
        boolean z3;
        int i6;
        long j6;
        String str2;
        Drawable drawable3;
        float dimension;
        Drawable drawable4;
        String str3;
        Drawable drawable5;
        Drawable drawable6;
        boolean z4;
        long j7;
        String str4;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        ObservableInt observableInt4;
        boolean z5;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        in.swiggy.android.dish.dishviewmodels.n nVar = this.D;
        in.swiggy.android.dish.badge.f fVar = this.F;
        in.swiggy.android.dish.badge.h hVar = this.E;
        long j8 = 319 & j2;
        float dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j8 != 0) {
            long j9 = j2 & 288;
            if (j9 != 0) {
                if (nVar != null) {
                    z2 = nVar.f43634k;
                    j3 = 304;
                    z4 = nVar.f43633j;
                    i5 = nVar.n;
                    j4 = 296;
                    z3 = nVar.f43635l;
                    str3 = nVar.f43636m;
                    j5 = 292;
                    drawable5 = nVar.f43632i;
                    drawable6 = nVar.f43630g;
                    z5 = nVar.f43627d;
                    drawable4 = nVar.f43631h;
                } else {
                    j3 = 304;
                    j4 = 296;
                    j5 = 292;
                    drawable4 = null;
                    str3 = null;
                    drawable5 = null;
                    drawable6 = null;
                    z2 = false;
                    z5 = false;
                    z4 = false;
                    i5 = 0;
                    z3 = false;
                }
                if (j9 != 0) {
                    j2 |= z5 ? 5120L : 2560L;
                }
                AppCompatImageView appCompatImageView = this.y;
                dimension2 = z5 ? appCompatImageView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_2dp) : appCompatImageView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_5dp);
                dimension = this.A.getResources().getDimension(z5 ? in.swiggy.android.commonsui.ui.g.dimen_3dp : in.swiggy.android.commonsui.ui.g.dimen_4dp);
                j2 = j2;
            } else {
                j3 = 304;
                j4 = 296;
                j5 = 292;
                dimension = 0.0f;
                drawable4 = null;
                str3 = null;
                drawable5 = null;
                drawable6 = null;
                z2 = false;
                z4 = false;
                i5 = 0;
                z3 = false;
            }
            if ((j2 & 289) != 0) {
                ObservableField observableField = nVar != null ? nVar.f43629f : null;
                j7 = j2;
                R(0, observableField);
                if (observableField != null) {
                    str4 = (String) observableField.e();
                }
                if ((j7 & 290) == 0) {
                    i7 = 0;
                } else {
                    if (nVar != null) {
                        observableInt4 = nVar.q;
                    } else {
                        observableInt4 = null;
                    }
                    R(1, observableInt4);
                    if (observableInt4 != null) {
                        i7 = observableInt4.b;
                    } else {
                        i7 = 0;
                    }
                }
                if ((j7 & j5) != 0) {
                    if (nVar != null) {
                        observableInt3 = nVar.p;
                    } else {
                        observableInt3 = null;
                    }
                    i8 = i7;
                    R(2, observableInt3);
                    i9 = observableInt3 != null ? observableInt3.b : 0;
                    if ((j7 & j4) != 0) {
                        if (nVar != null) {
                            observableInt2 = nVar.r;
                        } else {
                            observableInt2 = null;
                        }
                        i10 = i9;
                        R(3, observableInt2);
                        i11 = observableInt2 != null ? observableInt2.b : 0;
                        if ((j7 & j3) == 0) {
                            Drawable drawable7 = drawable6;
                            drawable2 = drawable4;
                            z = z4;
                            drawable = drawable7;
                            i4 = i11;
                            str = str4;
                            str2 = str3;
                            drawable3 = drawable5;
                            f2 = dimension2;
                            j6 = j7;
                            i2 = i10;
                            i6 = 0;
                            f3 = dimension;
                            i3 = i8;
                        } else {
                            if (nVar != null) {
                                observableInt = nVar.o;
                            } else {
                                observableInt = null;
                            }
                            R(4, observableInt);
                            if (observableInt != null) {
                                Drawable drawable8 = drawable6;
                                drawable2 = drawable4;
                                z = z4;
                                drawable = drawable8;
                                i4 = i11;
                                str = str4;
                                str2 = str3;
                                drawable3 = drawable5;
                                f2 = dimension2;
                                j6 = j7;
                                i6 = observableInt.b;
                                f3 = dimension;
                                i3 = i8;
                                i2 = i10;
                            } else {
                                Drawable drawable9 = drawable6;
                                drawable2 = drawable4;
                                z = z4;
                                drawable = drawable9;
                                i4 = i11;
                                str = str4;
                                str2 = str3;
                                drawable3 = drawable5;
                                f2 = dimension2;
                                j6 = j7;
                                i2 = i10;
                                i6 = 0;
                                f3 = dimension;
                                i3 = i8;
                            }
                        }
                    } else {
                        i10 = i9;
                    }
                    if ((j7 & j3) == 0) {
                        Drawable drawable10 = drawable6;
                        drawable2 = drawable4;
                        z = z4;
                        drawable = drawable10;
                        i4 = i11;
                        str = str4;
                        str2 = str3;
                        drawable3 = drawable5;
                        f2 = dimension2;
                        j6 = j7;
                        i2 = i10;
                        i6 = 0;
                        f3 = dimension;
                        i3 = i8;
                    } else {
                        if (nVar != null) {
                            observableInt = nVar.o;
                        } else {
                            observableInt = null;
                        }
                        R(4, observableInt);
                        if (observableInt != null) {
                            Drawable drawable11 = drawable6;
                            drawable2 = drawable4;
                            z = z4;
                            drawable = drawable11;
                            i4 = i11;
                            str = str4;
                            str2 = str3;
                            drawable3 = drawable5;
                            f2 = dimension2;
                            j6 = j7;
                            i6 = observableInt.b;
                            f3 = dimension;
                            i3 = i8;
                            i2 = i10;
                        } else {
                            Drawable drawable12 = drawable6;
                            drawable2 = drawable4;
                            z = z4;
                            drawable = drawable12;
                            i4 = i11;
                            str = str4;
                            str2 = str3;
                            drawable3 = drawable5;
                            f2 = dimension2;
                            j6 = j7;
                            i2 = i10;
                            i6 = 0;
                            f3 = dimension;
                            i3 = i8;
                        }
                    }
                } else {
                    i8 = i7;
                }
                if ((j7 & j4) != 0) {
                    if (nVar != null) {
                        observableInt2 = nVar.r;
                    } else {
                        observableInt2 = null;
                    }
                    i10 = i9;
                    R(3, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j7 & j3) == 0) {
                        Drawable drawable13 = drawable6;
                        drawable2 = drawable4;
                        z = z4;
                        drawable = drawable13;
                        i4 = i11;
                        str = str4;
                        str2 = str3;
                        drawable3 = drawable5;
                        f2 = dimension2;
                        j6 = j7;
                        i2 = i10;
                        i6 = 0;
                        f3 = dimension;
                        i3 = i8;
                    } else {
                        if (nVar != null) {
                            observableInt = nVar.o;
                        } else {
                            observableInt = null;
                        }
                        R(4, observableInt);
                        if (observableInt != null) {
                            Drawable drawable14 = drawable6;
                            drawable2 = drawable4;
                            z = z4;
                            drawable = drawable14;
                            i4 = i11;
                            str = str4;
                            str2 = str3;
                            drawable3 = drawable5;
                            f2 = dimension2;
                            j6 = j7;
                            i6 = observableInt.b;
                            f3 = dimension;
                            i3 = i8;
                            i2 = i10;
                        } else {
                            Drawable drawable15 = drawable6;
                            drawable2 = drawable4;
                            z = z4;
                            drawable = drawable15;
                            i4 = i11;
                            str = str4;
                            str2 = str3;
                            drawable3 = drawable5;
                            f2 = dimension2;
                            j6 = j7;
                            i2 = i10;
                            i6 = 0;
                            f3 = dimension;
                            i3 = i8;
                        }
                    }
                } else {
                    i10 = i9;
                }
                if ((j7 & j3) == 0) {
                    Drawable drawable16 = drawable6;
                    drawable2 = drawable4;
                    z = z4;
                    drawable = drawable16;
                    i4 = i11;
                    str = str4;
                    str2 = str3;
                    drawable3 = drawable5;
                    f2 = dimension2;
                    j6 = j7;
                    i2 = i10;
                    i6 = 0;
                    f3 = dimension;
                    i3 = i8;
                } else {
                    if (nVar != null) {
                        observableInt = nVar.o;
                    } else {
                        observableInt = null;
                    }
                    R(4, observableInt);
                    if (observableInt != null) {
                        Drawable drawable17 = drawable6;
                        drawable2 = drawable4;
                        z = z4;
                        drawable = drawable17;
                        i4 = i11;
                        str = str4;
                        str2 = str3;
                        drawable3 = drawable5;
                        f2 = dimension2;
                        j6 = j7;
                        i6 = observableInt.b;
                        f3 = dimension;
                        i3 = i8;
                        i2 = i10;
                    } else {
                        Drawable drawable18 = drawable6;
                        drawable2 = drawable4;
                        z = z4;
                        drawable = drawable18;
                        i4 = i11;
                        str = str4;
                        str2 = str3;
                        drawable3 = drawable5;
                        f2 = dimension2;
                        j6 = j7;
                        i2 = i10;
                        i6 = 0;
                        f3 = dimension;
                        i3 = i8;
                    }
                }
            } else {
                j7 = j2;
            }
            str4 = null;
            if ((j7 & 290) == 0) {
                i7 = 0;
            } else {
                if (nVar != null) {
                    observableInt4 = nVar.q;
                } else {
                    observableInt4 = null;
                }
                R(1, observableInt4);
                if (observableInt4 != null) {
                    i7 = observableInt4.b;
                } else {
                    i7 = 0;
                }
            }
            if ((j7 & j5) != 0) {
                if (nVar != null) {
                    observableInt3 = nVar.p;
                } else {
                    observableInt3 = null;
                }
                i8 = i7;
                R(2, observableInt3);
                if (observableInt3 != null) {
                }
                if ((j7 & j4) != 0) {
                    if (nVar != null) {
                        observableInt2 = nVar.r;
                    } else {
                        observableInt2 = null;
                    }
                    i10 = i9;
                    R(3, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j7 & j3) == 0) {
                        Drawable drawable19 = drawable6;
                        drawable2 = drawable4;
                        z = z4;
                        drawable = drawable19;
                        i4 = i11;
                        str = str4;
                        str2 = str3;
                        drawable3 = drawable5;
                        f2 = dimension2;
                        j6 = j7;
                        i2 = i10;
                        i6 = 0;
                        f3 = dimension;
                        i3 = i8;
                    } else {
                        if (nVar != null) {
                            observableInt = nVar.o;
                        } else {
                            observableInt = null;
                        }
                        R(4, observableInt);
                        if (observableInt != null) {
                            Drawable drawable110 = drawable6;
                            drawable2 = drawable4;
                            z = z4;
                            drawable = drawable110;
                            i4 = i11;
                            str = str4;
                            str2 = str3;
                            drawable3 = drawable5;
                            f2 = dimension2;
                            j6 = j7;
                            i6 = observableInt.b;
                            f3 = dimension;
                            i3 = i8;
                            i2 = i10;
                        } else {
                            Drawable drawable111 = drawable6;
                            drawable2 = drawable4;
                            z = z4;
                            drawable = drawable111;
                            i4 = i11;
                            str = str4;
                            str2 = str3;
                            drawable3 = drawable5;
                            f2 = dimension2;
                            j6 = j7;
                            i2 = i10;
                            i6 = 0;
                            f3 = dimension;
                            i3 = i8;
                        }
                    }
                } else {
                    i10 = i9;
                }
                if ((j7 & j3) == 0) {
                    Drawable drawable112 = drawable6;
                    drawable2 = drawable4;
                    z = z4;
                    drawable = drawable112;
                    i4 = i11;
                    str = str4;
                    str2 = str3;
                    drawable3 = drawable5;
                    f2 = dimension2;
                    j6 = j7;
                    i2 = i10;
                    i6 = 0;
                    f3 = dimension;
                    i3 = i8;
                } else {
                    if (nVar != null) {
                        observableInt = nVar.o;
                    } else {
                        observableInt = null;
                    }
                    R(4, observableInt);
                    if (observableInt != null) {
                        Drawable drawable113 = drawable6;
                        drawable2 = drawable4;
                        z = z4;
                        drawable = drawable113;
                        i4 = i11;
                        str = str4;
                        str2 = str3;
                        drawable3 = drawable5;
                        f2 = dimension2;
                        j6 = j7;
                        i6 = observableInt.b;
                        f3 = dimension;
                        i3 = i8;
                        i2 = i10;
                    } else {
                        Drawable drawable114 = drawable6;
                        drawable2 = drawable4;
                        z = z4;
                        drawable = drawable114;
                        i4 = i11;
                        str = str4;
                        str2 = str3;
                        drawable3 = drawable5;
                        f2 = dimension2;
                        j6 = j7;
                        i2 = i10;
                        i6 = 0;
                        f3 = dimension;
                        i3 = i8;
                    }
                }
            } else {
                i8 = i7;
            }
            if ((j7 & j4) != 0) {
                if (nVar != null) {
                    observableInt2 = nVar.r;
                } else {
                    observableInt2 = null;
                }
                i10 = i9;
                R(3, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j7 & j3) == 0) {
                    Drawable drawable115 = drawable6;
                    drawable2 = drawable4;
                    z = z4;
                    drawable = drawable115;
                    i4 = i11;
                    str = str4;
                    str2 = str3;
                    drawable3 = drawable5;
                    f2 = dimension2;
                    j6 = j7;
                    i2 = i10;
                    i6 = 0;
                    f3 = dimension;
                    i3 = i8;
                } else {
                    if (nVar != null) {
                        observableInt = nVar.o;
                    } else {
                        observableInt = null;
                    }
                    R(4, observableInt);
                    if (observableInt != null) {
                        Drawable drawable116 = drawable6;
                        drawable2 = drawable4;
                        z = z4;
                        drawable = drawable116;
                        i4 = i11;
                        str = str4;
                        str2 = str3;
                        drawable3 = drawable5;
                        f2 = dimension2;
                        j6 = j7;
                        i6 = observableInt.b;
                        f3 = dimension;
                        i3 = i8;
                        i2 = i10;
                    } else {
                        Drawable drawable117 = drawable6;
                        drawable2 = drawable4;
                        z = z4;
                        drawable = drawable117;
                        i4 = i11;
                        str = str4;
                        str2 = str3;
                        drawable3 = drawable5;
                        f2 = dimension2;
                        j6 = j7;
                        i2 = i10;
                        i6 = 0;
                        f3 = dimension;
                        i3 = i8;
                    }
                }
            } else {
                i10 = i9;
            }
            if ((j7 & j3) == 0) {
                Drawable drawable118 = drawable6;
                drawable2 = drawable4;
                z = z4;
                drawable = drawable118;
                i4 = i11;
                str = str4;
                str2 = str3;
                drawable3 = drawable5;
                f2 = dimension2;
                j6 = j7;
                i2 = i10;
                i6 = 0;
                f3 = dimension;
                i3 = i8;
            } else {
                if (nVar != null) {
                    observableInt = nVar.o;
                } else {
                    observableInt = null;
                }
                R(4, observableInt);
                if (observableInt != null) {
                    Drawable drawable119 = drawable6;
                    drawable2 = drawable4;
                    z = z4;
                    drawable = drawable119;
                    i4 = i11;
                    str = str4;
                    str2 = str3;
                    drawable3 = drawable5;
                    f2 = dimension2;
                    j6 = j7;
                    i6 = observableInt.b;
                    f3 = dimension;
                    i3 = i8;
                    i2 = i10;
                } else {
                    Drawable drawable1110 = drawable6;
                    drawable2 = drawable4;
                    z = z4;
                    drawable = drawable1110;
                    i4 = i11;
                    str = str4;
                    str2 = str3;
                    drawable3 = drawable5;
                    f2 = dimension2;
                    j6 = j7;
                    i2 = i10;
                    i6 = 0;
                    f3 = dimension;
                    i3 = i8;
                }
            }
        } else {
            j3 = 304;
            j4 = 296;
            j5 = 292;
            f2 = 0.0f;
            f3 = 0.0f;
            drawable = null;
            drawable2 = null;
            str = null;
            i2 = 0;
            z = false;
            i3 = 0;
            z2 = false;
            i4 = 0;
            i5 = 0;
            z3 = false;
            i6 = 0;
            j6 = j2;
            str2 = null;
            drawable3 = null;
        }
        long j10 = j6 & 320;
        if ((j6 & 384) != 0) {
            in.swiggy.android.feature.home.bookinghud.f.G(this.w, hVar, OneColDishBadgeSlotProvider$BadgePosition.ABOVE_TITLE);
        }
        if (j10 != 0) {
            in.swiggy.android.feature.home.bookinghud.f.F(this.x, fVar, HalfCardDishBadgeSlotProvider$BadgePosition.ABOVE_TITLE);
        }
        if ((j6 & 288) != 0) {
            kotlin.jvm.internal.m.i0(this.y, f2);
            this.y.setImageDrawable(drawable2);
            com.facebook.appevents.c.z0(this.y, z);
            kotlin.jvm.internal.m.j0(this.y, i5);
            com.facebook.appevents.c.z0(this.z, z3);
            com.google.android.play.core.splitinstall.l.K(this.z, str2, BucketKey$BucketKeyValue.PASSIVE);
            this.A.setImageDrawable(drawable3);
            kotlin.jvm.internal.m.i0(this.A, f3);
            com.facebook.appevents.c.z0(this.A, z2);
            this.C.setImageDrawable(drawable);
        }
        if ((j6 & j5) != 0) {
            com.facebook.appevents.c.l0(this.y, i2);
        }
        if ((j6 & 290) != 0) {
            com.facebook.appevents.c.l0(this.A, i3);
        }
        if ((j6 & j4) != 0) {
            com.facebook.appevents.c.k0(this.B, i4);
        }
        if ((j6 & j3) != 0) {
            com.facebook.appevents.c.l0(this.C, i6);
        }
        if ((j6 & 289) == 0 || androidx.databinding.z.p < 4) {
            return;
        }
        this.C.setContentDescription(str);
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 256L;
        }
        C();
    }
}
