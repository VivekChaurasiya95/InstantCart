package in.swiggy.android.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b1 extends androidx.databinding.z {
    public long A;
    public final /* synthetic */ int w;
    public in.swiggy.android.irctc.header.d x;
    public final ImageView y;
    public final DlsTextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(androidx.databinding.g gVar, View view, int i2) {
        super(2, view, gVar);
        this.w = i2;
        switch (i2) {
            case 1:
                Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, null);
                super(2, view, gVar);
                this.A = -1L;
                ((LinearLayout) objArrX[0]).setTag(null);
                ImageView imageView = (ImageView) objArrX[1];
                this.y = imageView;
                imageView.setTag(null);
                DlsTextView dlsTextView = (DlsTextView) objArrX[2];
                this.z = dlsTextView;
                dlsTextView.setTag(null);
                K(view);
                t();
                break;
            default:
                Object[] objArrX2 = androidx.databinding.z.x(gVar, view, 3, null, null);
                ImageView imageView2 = (ImageView) objArrX2[1];
                LinearLayout linearLayout = (LinearLayout) objArrX2[0];
                DlsTextView dlsTextView2 = (DlsTextView) objArrX2[2];
                this.y = imageView2;
                this.z = dlsTextView2;
                this.A = -1L;
                imageView2.setTag(null);
                linearLayout.setTag(null);
                dlsTextView2.setTag(null);
                K(view);
                t();
                break;
        }
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (this.w) {
            case 0:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.A |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.A |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            default:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.A |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.A |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        switch (this.w) {
            case 0:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.irctc.header.d) obj;
                synchronized (this) {
                    this.A |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            default:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.irctc.header.d) obj;
                synchronized (this) {
                    this.A |= 4;
                    break;
                }
                c(225);
                C();
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    /* JADX WARN: Code duplicated, block: B:96:0x014a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r25v0, types: [androidx.databinding.z, in.swiggy.android.databinding.b1] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2, types: [android.graphics.drawable.Drawable] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        boolean z;
        String str;
        String str2;
        TextStyle textStyle;
        TextColor textColor;
        ?? r9;
        String str3;
        int iN;
        String str4;
        Object obj;
        ?? r10;
        Object obj2;
        boolean z2;
        long j4;
        String str5;
        Drawable drawable;
        String str6;
        String str7;
        ObservableField observableField;
        int i2 = 0;
        long j5 = 0;
        switch (this.w) {
            case 0:
                synchronized (this) {
                    j2 = this.A;
                    this.A = 0L;
                    break;
                }
                in.swiggy.android.irctc.header.d dVar = this.x;
                long j6 = 15 & j2;
                float dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if (j6 != 0) {
                    long j7 = j2 & 12;
                    if (j7 != 0) {
                        if (dVar != null) {
                            z2 = dVar.f55316c;
                            z = dVar.b;
                            in.swiggy.android.mvvm.services.k kVar = dVar.f55317d;
                            if (kVar == null) {
                                Intrinsics.l("resourcesService");
                                throw null;
                            }
                            str3 = null;
                            iN = kVar.n(z2 ? in.swiggy.android.commonsui.ui.g.dimen_14dp : in.swiggy.android.commonsui.ui.g.dimen_16dp);
                        } else {
                            str3 = null;
                            z2 = false;
                            z = false;
                            iN = 0;
                        }
                        if (j7 != 0) {
                            j2 |= z2 ? 512L : 256L;
                        }
                        if ((j2 & 12) != j5) {
                            j2 |= z ? 160L : 80L;
                        }
                        dimension = this.y.getResources().getDimension(z2 ? in.swiggy.android.q.dimen_1dp : in.swiggy.android.q.dimen_0dp);
                        textStyle = TextStyle.BODY3_MEDIUM;
                        textColor = z ? TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE : TextColor.TEXT_COLOR_MED_EMPHASIS;
                    } else {
                        j5 = 0;
                        str3 = null;
                        z = false;
                        iN = 0;
                        textStyle = null;
                        textColor = null;
                    }
                    j3 = 13;
                    if ((j2 & 13) != j5) {
                        if (dVar != null) {
                            obj2 = (Drawable) dVar.f55319f.getF87262a();
                            r10 = dVar.f55321h;
                        } else {
                            String str8 = str3;
                            r10 = str8;
                            obj2 = str8;
                        }
                        R(0, r10);
                        if (r10 != 0) {
                            str4 = (String) r10.e();
                            obj = obj2;
                        } else {
                            str4 = str3;
                            obj = obj2;
                        }
                    } else {
                        str4 = str3;
                        obj = str4;
                    }
                    if ((j2 & 14) == j5) {
                        str = str4;
                        i2 = iN;
                        str2 = str3;
                        r9 = obj;
                    } else {
                        ?? r0 = dVar != null ? dVar.f55320g : str3;
                        R(1, r0);
                        if (r0 != 0) {
                            str2 = (String) r0.e();
                            str = str4;
                            i2 = iN;
                            r9 = obj;
                        } else {
                            str = str4;
                            i2 = iN;
                            str2 = str3;
                            r9 = obj;
                        }
                    }
                } else {
                    j5 = 0;
                    j3 = 13;
                    z = false;
                    str = null;
                    str2 = null;
                    textStyle = null;
                    textColor = null;
                    r9 = 0;
                }
                if ((12 & j2) != j5) {
                    androidx.compose.foundation.text.contextmenu.internal.z.U(this.y, i2);
                    androidx.compose.foundation.text.contextmenu.internal.z.R(this.y, i2);
                    kotlin.jvm.internal.m.i0(this.y, dimension);
                    kotlin.jvm.internal.m.f0(this.y, dimension);
                    in.swiggy.android.commonsui.bindingadapters.u.n(this.z, textColor);
                    in.swiggy.android.commonsui.bindingadapters.u.o(this.z, textStyle);
                    in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.j(this.z, z, -0.33f);
                }
                if ((j2 & j3) != j5) {
                    com.google.android.play.core.splitinstall.l.J(this.y, str, r9, BucketKey$BucketKeyValue.PASSIVE);
                }
                if ((j2 & 14) != j5) {
                    com.bumptech.glide.d.y0(this.z, str2);
                    return;
                }
                return;
            default:
                synchronized (this) {
                    j4 = this.A;
                    this.A = 0L;
                    break;
                }
                in.swiggy.android.irctc.header.d dVar2 = this.x;
                if ((15 & j4) != 0) {
                    if ((j4 & 13) != 0) {
                        if (dVar2 != null) {
                            drawable = (Drawable) dVar2.f55319f.getF87262a();
                            observableField = dVar2.f55321h;
                        } else {
                            drawable = null;
                            observableField = null;
                        }
                        R(0, observableField);
                        str7 = observableField != null ? (String) observableField.e() : null;
                    } else {
                        str7 = null;
                        drawable = null;
                    }
                    if ((j4 & 14) == 0) {
                        str6 = str7;
                        str5 = null;
                    } else {
                        ObservableField observableField2 = dVar2 != null ? dVar2.f55320g : null;
                        R(1, observableField2);
                        if (observableField2 != null) {
                            str5 = (String) observableField2.e();
                            str6 = str7;
                        } else {
                            str6 = str7;
                            str5 = null;
                        }
                    }
                } else {
                    str5 = null;
                    drawable = null;
                    str6 = null;
                }
                if ((j4 & 13) != 0) {
                    com.google.android.play.core.splitinstall.l.J(this.y, str6, drawable, BucketKey$BucketKeyValue.PASSIVE);
                }
                if ((j4 & 14) != 0) {
                    com.bumptech.glide.d.y0(this.z, str5);
                    return;
                }
                return;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    try {
                        return this.A != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.A != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    this.A = 8L;
                    break;
                }
                C();
                return;
            default:
                synchronized (this) {
                    this.A = 8L;
                    break;
                }
                C();
                return;
        }
    }
}
