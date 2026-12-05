package in.swiggy.android.orderdetails.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.orderdetails.viewmodel.i;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.view.SwiggyTextView;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends z {
    public static final SparseIntArray C;
    public final SwiggyTextView A;
    public long B;
    public final AppCompatImageView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public i z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.orderdetails.f.titleLayout, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, null, C);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        this.w = appCompatImageView;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.B = -1L;
        appCompatImageView.setTag(null);
        dlsTextView.setTag(null);
        ((LinearLayout) objArrX[0]).setTag(null);
        SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX[4];
        this.A = swiggyTextView;
        swiggyTextView.setTag(null);
        dlsTextView2.setTag(null);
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
        if (i2 != 4) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.z = (i) obj;
        synchronized (this) {
            this.B |= 32;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x008f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0094  */
    /* JADX WARN: Code duplicated, block: B:45:0x009d  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00af  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00be  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f8  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        String str;
        String string;
        Drawable drawable;
        String str2;
        String str3;
        String str4;
        int i2;
        boolean z;
        String str5;
        long j6;
        int i3;
        String str6;
        String string2;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableBoolean observableBoolean;
        boolean z2;
        long j7;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        i iVar = this.z;
        String str7 = null;
        if ((127 & j2) != 0) {
            if ((j2 & 96) == 0 || iVar == null) {
                j4 = 112;
                string = null;
                drawable = null;
            } else {
                j4 = 112;
                boolean zEquals = ((String) iVar.f61233i.b).equals(MenuItem.VEG);
                k kVar = iVar.f61236l;
                string = zEquals ? kVar.getString(in.swiggy.android.orderdetails.i.item_is_veg) : kVar.getString(in.swiggy.android.orderdetails.i.item_is_not_veg);
                drawable = iVar.f61235k;
            }
            if ((j2 & 97) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean2 = iVar != null ? iVar.f61232h : null;
                R(0, observableBoolean2);
                if (observableBoolean2 != null) {
                    z = observableBoolean2.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & 98) != 0) {
                ObservableField observableField3 = iVar != null ? iVar.b : null;
                j5 = 104;
                R(1, observableField3);
                if (observableField3 != null) {
                    str5 = (String) observableField3.e();
                }
                j6 = j2 & 100;
                if (j6 != 0) {
                    if (iVar != null) {
                        observableBoolean = iVar.f61234j;
                    } else {
                        observableBoolean = null;
                    }
                    j3 = 100;
                    R(2, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                    } else {
                        z2 = false;
                    }
                    if (j6 != 0) {
                        if (z2) {
                            j7 = 256;
                        } else {
                            j7 = 128;
                        }
                        j2 |= j7;
                    }
                    if (z2) {
                        i3 = 4;
                    }
                    if ((j2 & j5) != 0) {
                        if (iVar != null) {
                            observableField2 = iVar.f61227c;
                        } else {
                            observableField2 = null;
                        }
                        R(3, observableField2);
                        if (observableField2 != null) {
                            str6 = (String) observableField2.e();
                        } else {
                            str6 = null;
                        }
                        string2 = this.y.getResources().getString(in.swiggy.android.orderdetails.i.menu_price_content_description, str6);
                    } else {
                        str6 = null;
                        string2 = null;
                    }
                    if ((j2 & j4) != 0) {
                        if (iVar != null) {
                            observableField = iVar.f61226a;
                        } else {
                            observableField = null;
                        }
                        R(4, observableField);
                        if (observableField != null) {
                            str7 = (String) observableField.e();
                        }
                    }
                    str4 = string2;
                    str = str7;
                    str3 = str6;
                    str2 = str5;
                    i2 = i3;
                } else {
                    j3 = 100;
                }
                i3 = 0;
                if ((j2 & j5) != 0) {
                    if (iVar != null) {
                        observableField2 = iVar.f61227c;
                    } else {
                        observableField2 = null;
                    }
                    R(3, observableField2);
                    if (observableField2 != null) {
                        str6 = (String) observableField2.e();
                    } else {
                        str6 = null;
                    }
                    string2 = this.y.getResources().getString(in.swiggy.android.orderdetails.i.menu_price_content_description, str6);
                } else {
                    str6 = null;
                    string2 = null;
                }
                if ((j2 & j4) != 0) {
                    if (iVar != null) {
                        observableField = iVar.f61226a;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    if (observableField != null) {
                        str7 = (String) observableField.e();
                    }
                }
                str4 = string2;
                str = str7;
                str3 = str6;
                str2 = str5;
                i2 = i3;
            } else {
                j5 = 104;
            }
            str5 = null;
            j6 = j2 & 100;
            if (j6 != 0) {
                if (iVar != null) {
                    observableBoolean = iVar.f61234j;
                } else {
                    observableBoolean = null;
                }
                j3 = 100;
                R(2, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
                if (j6 != 0) {
                    if (z2) {
                        j7 = 256;
                    } else {
                        j7 = 128;
                    }
                    j2 |= j7;
                }
                if (z2) {
                    i3 = 4;
                }
                if ((j2 & j5) != 0) {
                    if (iVar != null) {
                        observableField2 = iVar.f61227c;
                    } else {
                        observableField2 = null;
                    }
                    R(3, observableField2);
                    if (observableField2 != null) {
                        str6 = (String) observableField2.e();
                    } else {
                        str6 = null;
                    }
                    string2 = this.y.getResources().getString(in.swiggy.android.orderdetails.i.menu_price_content_description, str6);
                } else {
                    str6 = null;
                    string2 = null;
                }
                if ((j2 & j4) != 0) {
                    if (iVar != null) {
                        observableField = iVar.f61226a;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    if (observableField != null) {
                        str7 = (String) observableField.e();
                    }
                }
                str4 = string2;
                str = str7;
                str3 = str6;
                str2 = str5;
                i2 = i3;
            } else {
                j3 = 100;
            }
            i3 = 0;
            if ((j2 & j5) != 0) {
                if (iVar != null) {
                    observableField2 = iVar.f61227c;
                } else {
                    observableField2 = null;
                }
                R(3, observableField2);
                if (observableField2 != null) {
                    str6 = (String) observableField2.e();
                } else {
                    str6 = null;
                }
                string2 = this.y.getResources().getString(in.swiggy.android.orderdetails.i.menu_price_content_description, str6);
            } else {
                str6 = null;
                string2 = null;
            }
            if ((j2 & j4) != 0) {
                if (iVar != null) {
                    observableField = iVar.f61226a;
                } else {
                    observableField = null;
                }
                R(4, observableField);
                if (observableField != null) {
                    str7 = (String) observableField.e();
                }
            }
            str4 = string2;
            str = str7;
            str3 = str6;
            str2 = str5;
            i2 = i3;
        } else {
            j3 = 100;
            j4 = 112;
            j5 = 104;
            str = null;
            string = null;
            drawable = null;
            str2 = null;
            str3 = null;
            str4 = null;
            i2 = 0;
            z = false;
        }
        if ((j2 & 96) != 0) {
            this.w.setImageDrawable(drawable);
            if (z.p >= 4) {
                this.w.setContentDescription(string);
            }
        }
        if ((j2 & j3) != 0) {
            m.d(this.w, i2);
        }
        if ((j2 & j4) != 0) {
            this.x.setText(str);
        }
        if ((j2 & 98) != 0) {
            com.bumptech.glide.d.y0(this.A, str2);
        }
        if ((j2 & 97) != 0) {
            com.facebook.appevents.c.z0(this.A, z);
        }
        if ((j2 & j5) != 0) {
            this.y.setText(str3);
            if (z.p >= 4) {
                this.y.setContentDescription(str4);
            }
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
            this.B = 64L;
        }
        C();
    }
}
