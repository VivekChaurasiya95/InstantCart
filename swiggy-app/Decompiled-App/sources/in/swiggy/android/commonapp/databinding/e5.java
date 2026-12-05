package in.swiggy.android.commonapp.databinding;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.ObservableLong;
import in.swiggy.android.commonsui.view.ExpirationTimerView;

/* JADX INFO: loaded from: classes4.dex */
public final class e5 extends androidx.databinding.z {
    public in.swiggy.android.feature.listing.reminderbanner.d A;
    public final LinearLayoutCompat B;
    public long C;
    public final TextView w;
    public final ExpirationTimerView x;
    public final AppCompatImageView y;
    public final AppCompatImageView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5(androidx.databinding.g gVar, View view) {
        super(7, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, null);
        TextView textView = (TextView) objArrX[3];
        ExpirationTimerView expirationTimerView = (ExpirationTimerView) objArrX[4];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[2];
        this.w = textView;
        this.x = expirationTimerView;
        this.y = appCompatImageView;
        this.z = appCompatImageView2;
        this.C = -1L;
        textView.setTag(null);
        expirationTimerView.setTag(null);
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrX[0];
        this.B = linearLayoutCompat;
        linearLayoutCompat.setTag(null);
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (i2) {
            case 0:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 64;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.feature.listing.reminderbanner.d) obj);
        return true;
    }

    public final void Z(in.swiggy.android.feature.listing.reminderbanner.d dVar) {
        this.A = dVar;
        synchronized (this) {
            this.C |= 128;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0086  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x009d  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:77:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0101  */
    /* JADX WARN: Code duplicated, block: B:93:0x0104  */
    /* JADX WARN: Code duplicated, block: B:96:0x010c  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        in.swiggy.android.commonsui.view.b bVar;
        String str;
        String str2;
        long j7;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        int i6;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableBoolean observableBoolean;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.feature.listing.reminderbanner.d dVar = this.A;
        int i7 = (j2 & 256) != 0 ? in.swiggy.android.dls.f.textAppearanceDiscountSubheader2 : 0;
        in.swiggy.android.commonsui.view.b bVar2 = null;
        if ((511 & j2) != 0) {
            long j8 = j2 & 385;
            j3 = 0;
            if (j8 != 0) {
                ObservableBoolean observableBoolean2 = dVar != null ? dVar.f49533m : null;
                R(0, observableBoolean2);
                boolean z2 = observableBoolean2 != null ? observableBoolean2.b : false;
                if (j8 != 0) {
                    j2 |= z2 ? 5120L : 2560L;
                }
                i3 = 8;
                i5 = z2 ? 8 : 0;
                if (z2) {
                    i3 = 0;
                }
            } else {
                i3 = 0;
                i5 = 0;
            }
            if ((j2 & 386) != 0) {
                ObservableLong observableLong = dVar != null ? dVar.f49530j : null;
                j4 = 256;
                R(1, observableLong);
                if (observableLong != null) {
                    j7 = observableLong.b;
                }
                if ((j2 & 388) == 0) {
                    i6 = 0;
                } else {
                    if (dVar != null) {
                        observableInt2 = dVar.f49523c;
                    } else {
                        observableInt2 = null;
                    }
                    R(2, observableInt2);
                    if (observableInt2 != null) {
                        i6 = observableInt2.b;
                    } else {
                        i6 = 0;
                    }
                }
                if ((j2 & 392) != 0) {
                    if (dVar != null) {
                        observableInt = dVar.f49532l;
                    } else {
                        observableInt = null;
                    }
                    j6 = 448;
                    R(3, observableInt);
                    int i8 = observableInt != null ? observableInt.b : 0;
                    if ((j2 & 400) == 0) {
                        z = false;
                    } else {
                        if (dVar != null) {
                            observableBoolean = dVar.f49531k;
                        } else {
                            observableBoolean = null;
                        }
                        R(4, observableBoolean);
                        if (observableBoolean != null) {
                            z = observableBoolean.b;
                        } else {
                            z = false;
                        }
                    }
                    if ((j2 & 384) != 0 || dVar == null) {
                        str = null;
                    } else {
                        str = dVar.o;
                    }
                    if ((j2 & 416) != 0) {
                        if (dVar != null) {
                            observableField2 = dVar.f49524d;
                        } else {
                            observableField2 = null;
                        }
                        j5 = 416;
                        R(5, observableField2);
                        if (observableField2 != null) {
                            str2 = (String) observableField2.e();
                        }
                        if ((j2 & j6) != 0) {
                            if (dVar != null) {
                                observableField = dVar.n;
                            } else {
                                observableField = null;
                            }
                            R(6, observableField);
                            if (observableField != null) {
                                bVar2 = (in.swiggy.android.commonsui.view.b) observableField.e();
                            }
                        }
                        i2 = i8;
                        i4 = i6;
                        bVar = bVar2;
                    } else {
                        j5 = 416;
                    }
                    str2 = null;
                    if ((j2 & j6) != 0) {
                        if (dVar != null) {
                            observableField = dVar.n;
                        } else {
                            observableField = null;
                        }
                        R(6, observableField);
                        if (observableField != null) {
                            bVar2 = (in.swiggy.android.commonsui.view.b) observableField.e();
                        }
                    }
                    i2 = i8;
                    i4 = i6;
                    bVar = bVar2;
                } else {
                    j6 = 448;
                }
                if ((j2 & 400) == 0) {
                    z = false;
                } else {
                    if (dVar != null) {
                        observableBoolean = dVar.f49531k;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                }
                if ((j2 & 384) != 0) {
                    str = null;
                } else {
                    str = null;
                }
                if ((j2 & 416) != 0) {
                    if (dVar != null) {
                        observableField2 = dVar.f49524d;
                    } else {
                        observableField2 = null;
                    }
                    j5 = 416;
                    R(5, observableField2);
                    if (observableField2 != null) {
                        str2 = (String) observableField2.e();
                    }
                    if ((j2 & j6) != 0) {
                        if (dVar != null) {
                            observableField = dVar.n;
                        } else {
                            observableField = null;
                        }
                        R(6, observableField);
                        if (observableField != null) {
                            bVar2 = (in.swiggy.android.commonsui.view.b) observableField.e();
                        }
                    }
                    i2 = i8;
                    i4 = i6;
                    bVar = bVar2;
                } else {
                    j5 = 416;
                }
                str2 = null;
                if ((j2 & j6) != 0) {
                    if (dVar != null) {
                        observableField = dVar.n;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                        bVar2 = (in.swiggy.android.commonsui.view.b) observableField.e();
                    }
                }
                i2 = i8;
                i4 = i6;
                bVar = bVar2;
            } else {
                j4 = 256;
            }
            j7 = 0;
            if ((j2 & 388) == 0) {
                i6 = 0;
            } else {
                if (dVar != null) {
                    observableInt2 = dVar.f49523c;
                } else {
                    observableInt2 = null;
                }
                R(2, observableInt2);
                if (observableInt2 != null) {
                    i6 = observableInt2.b;
                } else {
                    i6 = 0;
                }
            }
            if ((j2 & 392) != 0) {
                if (dVar != null) {
                    observableInt = dVar.f49532l;
                } else {
                    observableInt = null;
                }
                j6 = 448;
                R(3, observableInt);
                if (observableInt != null) {
                }
                if ((j2 & 400) == 0) {
                    z = false;
                } else {
                    if (dVar != null) {
                        observableBoolean = dVar.f49531k;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                }
                if ((j2 & 384) != 0) {
                    str = null;
                } else {
                    str = null;
                }
                if ((j2 & 416) != 0) {
                    if (dVar != null) {
                        observableField2 = dVar.f49524d;
                    } else {
                        observableField2 = null;
                    }
                    j5 = 416;
                    R(5, observableField2);
                    if (observableField2 != null) {
                        str2 = (String) observableField2.e();
                    }
                    if ((j2 & j6) != 0) {
                        if (dVar != null) {
                            observableField = dVar.n;
                        } else {
                            observableField = null;
                        }
                        R(6, observableField);
                        if (observableField != null) {
                            bVar2 = (in.swiggy.android.commonsui.view.b) observableField.e();
                        }
                    }
                    i2 = i8;
                    i4 = i6;
                    bVar = bVar2;
                } else {
                    j5 = 416;
                }
                str2 = null;
                if ((j2 & j6) != 0) {
                    if (dVar != null) {
                        observableField = dVar.n;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                        bVar2 = (in.swiggy.android.commonsui.view.b) observableField.e();
                    }
                }
                i2 = i8;
                i4 = i6;
                bVar = bVar2;
            } else {
                j6 = 448;
            }
            if ((j2 & 400) == 0) {
                z = false;
            } else {
                if (dVar != null) {
                    observableBoolean = dVar.f49531k;
                } else {
                    observableBoolean = null;
                }
                R(4, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & 384) != 0) {
                str = null;
            } else {
                str = null;
            }
            if ((j2 & 416) != 0) {
                if (dVar != null) {
                    observableField2 = dVar.f49524d;
                } else {
                    observableField2 = null;
                }
                j5 = 416;
                R(5, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.e();
                }
                if ((j2 & j6) != 0) {
                    if (dVar != null) {
                        observableField = dVar.n;
                    } else {
                        observableField = null;
                    }
                    R(6, observableField);
                    if (observableField != null) {
                        bVar2 = (in.swiggy.android.commonsui.view.b) observableField.e();
                    }
                }
                i2 = i8;
                i4 = i6;
                bVar = bVar2;
            } else {
                j5 = 416;
            }
            str2 = null;
            if ((j2 & j6) != 0) {
                if (dVar != null) {
                    observableField = dVar.n;
                } else {
                    observableField = null;
                }
                R(6, observableField);
                if (observableField != null) {
                    bVar2 = (in.swiggy.android.commonsui.view.b) observableField.e();
                }
            }
            i2 = i8;
            i4 = i6;
            bVar = bVar2;
        } else {
            j3 = 0;
            j4 = 256;
            j5 = 416;
            j6 = 448;
            bVar = null;
            str = null;
            str2 = null;
            j7 = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            z = false;
        }
        if ((j2 & j5) != j3) {
            com.bumptech.glide.d.y0(this.w, str2);
        }
        if ((j2 & j4) != j3) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.w, i7);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.x, i7);
        }
        if ((j2 & 388) != j3) {
            this.w.setTextColor(i4);
            this.x.setTextColor(i4);
            if (androidx.databinding.z.p >= 21) {
                this.y.setImageTintList(ColorStateList.valueOf(i4));
            }
        }
        if ((j2 & 386) != j3) {
            this.x.setExpiresIn(j7);
        }
        if ((j2 & j6) != j3) {
            this.x.setOnExpireListener(bVar);
        }
        if ((j2 & 400) != j3) {
            this.x.setShowTimerOnlyInLastHour(Boolean.valueOf(z));
        }
        if ((j2 & 392) != j3) {
            kotlin.jvm.internal.m.d(this.B, i2);
        }
        if ((j2 & 385) != j3) {
            kotlin.jvm.internal.m.d(this.y, i5);
            kotlin.jvm.internal.m.d(this.z, i3);
        }
        if ((j2 & 384) != j3) {
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.z, str);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 256L;
        }
        C();
    }
}
