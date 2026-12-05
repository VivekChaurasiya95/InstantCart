package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import kotlin.Unit;

/* JADX INFO: loaded from: classes4.dex */
public final class g3 extends f3 implements in.swiggy.android.commonapp.generated.callback.a {
    public static final SparseIntArray E;
    public final LinearLayoutCompat A;
    public final ImageCard B;
    public final com.example.widget_inline_filters.databinding.b C;
    public long D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.start_icon, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public g3(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, E);
        TextView textView = (TextView) objArrX[3];
        super(gVar, view, textView, (TextView) objArrX[2]);
        this.D = -1L;
        this.w.setTag(null);
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrX[0];
        this.A = linearLayoutCompat;
        linearLayoutCompat.setTag(null);
        ImageCard imageCard = (ImageCard) objArrX[1];
        this.B = imageCard;
        imageCard.setTag(null);
        this.x.setTag(null);
        K(view);
        this.C = new com.example.widget_inline_filters.databinding.b(this, 21);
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
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 16;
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
            this.D |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.feature.dbbpopup.view.viewmodel.p) obj);
        return true;
    }

    @Override // in.swiggy.android.commonapp.databinding.f3
    public final void Z(in.swiggy.android.feature.dbbpopup.view.viewmodel.p pVar) {
        this.y = pVar;
        synchronized (this) {
            this.D |= 64;
        }
        c(225);
        C();
    }

    @Override // in.swiggy.android.commonapp.generated.callback.a
    public final Unit a() {
        in.swiggy.android.feature.dbbpopup.datamodel.i iVar;
        CTAInfo cTAInfo;
        String link;
        in.swiggy.android.feature.dbbpopup.view.viewmodel.p pVar = this.y;
        if (pVar == null || (cTAInfo = (iVar = pVar.b).f48334d) == null || (link = cTAInfo.getLink()) == null) {
            return null;
        }
        pVar.f48492c.invoke(link, Integer.valueOf(pVar.f48491a), iVar.f48337g);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:35:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0072  */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:40:0x007c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091  */
    /* JADX WARN: Code duplicated, block: B:50:0x0099  */
    /* JADX WARN: Code duplicated, block: B:51:0x009c  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d1  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        String str;
        int i2;
        String str2;
        in.swiggy.android.dls.imageloading.g gVar;
        in.swiggy.android.dls.imageloading.h hVar;
        int i3;
        String str3;
        int i4;
        int i5;
        String str4;
        in.swiggy.android.dls.imageloading.g gVar2;
        String str5;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.feature.dbbpopup.view.viewmodel.p pVar = this.y;
        if ((255 & j2) != 0) {
            if ((j2 & 193) == 0) {
                str4 = null;
            } else {
                ObservableField observableField2 = pVar != null ? pVar.f48496g : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    str4 = (String) observableField2.e();
                } else {
                    str4 = null;
                }
            }
            if ((j2 & 192) == 0 || pVar == null) {
                j4 = 224;
                gVar2 = null;
                str5 = null;
                hVar = null;
            } else {
                gVar2 = pVar.f48501l;
                str5 = pVar.f48499j;
                j4 = 224;
                hVar = pVar.f48500k;
            }
            if ((j2 & 194) != 0) {
                ObservableInt observableInt4 = pVar != null ? pVar.f48495f : null;
                j5 = 208;
                R(1, observableInt4);
                i3 = observableInt4 != null ? observableInt4.b : 0;
                if ((j2 & 196) == 0) {
                    str3 = null;
                } else {
                    if (pVar != null) {
                        observableField = pVar.f48493d;
                    } else {
                        observableField = null;
                    }
                    R(2, observableField);
                    if (observableField != null) {
                        str3 = (String) observableField.e();
                    } else {
                        str3 = null;
                    }
                }
                if ((j2 & 200) != 0) {
                    if (pVar != null) {
                        observableInt3 = pVar.f48494e;
                    } else {
                        observableInt3 = null;
                    }
                    j3 = 200;
                    R(3, observableInt3);
                    i4 = observableInt3 != null ? observableInt3.b : 0;
                    if ((j2 & j5) == 0) {
                        i5 = 0;
                    } else {
                        if (pVar != null) {
                            observableInt2 = pVar.f48497h;
                        } else {
                            observableInt2 = null;
                        }
                        R(4, observableInt2);
                        if (observableInt2 != null) {
                            i5 = observableInt2.b;
                        } else {
                            i5 = 0;
                        }
                    }
                    if ((j2 & j4) == 0) {
                        str = str5;
                        str2 = str4;
                        gVar = gVar2;
                        i2 = 0;
                    } else {
                        if (pVar != null) {
                            observableInt = pVar.f48498i;
                        } else {
                            observableInt = null;
                        }
                        R(5, observableInt);
                        if (observableInt != null) {
                            in.swiggy.android.dls.imageloading.g gVar3 = gVar2;
                            i2 = observableInt.b;
                            str = str5;
                            str2 = str4;
                            gVar = gVar3;
                        } else {
                            str = str5;
                            str2 = str4;
                            gVar = gVar2;
                            i2 = 0;
                        }
                    }
                } else {
                    j3 = 200;
                }
                if ((j2 & j5) == 0) {
                    i5 = 0;
                } else {
                    if (pVar != null) {
                        observableInt2 = pVar.f48497h;
                    } else {
                        observableInt2 = null;
                    }
                    R(4, observableInt2);
                    if (observableInt2 != null) {
                        i5 = observableInt2.b;
                    } else {
                        i5 = 0;
                    }
                }
                if ((j2 & j4) == 0) {
                    str = str5;
                    str2 = str4;
                    gVar = gVar2;
                    i2 = 0;
                } else {
                    if (pVar != null) {
                        observableInt = pVar.f48498i;
                    } else {
                        observableInt = null;
                    }
                    R(5, observableInt);
                    if (observableInt != null) {
                        in.swiggy.android.dls.imageloading.g gVar4 = gVar2;
                        i2 = observableInt.b;
                        str = str5;
                        str2 = str4;
                        gVar = gVar4;
                    } else {
                        str = str5;
                        str2 = str4;
                        gVar = gVar2;
                        i2 = 0;
                    }
                }
            } else {
                j5 = 208;
            }
            if ((j2 & 196) == 0) {
                str3 = null;
            } else {
                if (pVar != null) {
                    observableField = pVar.f48493d;
                } else {
                    observableField = null;
                }
                R(2, observableField);
                if (observableField != null) {
                    str3 = (String) observableField.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & 200) != 0) {
                if (pVar != null) {
                    observableInt3 = pVar.f48494e;
                } else {
                    observableInt3 = null;
                }
                j3 = 200;
                R(3, observableInt3);
                if (observableInt3 != null) {
                }
                if ((j2 & j5) == 0) {
                    i5 = 0;
                } else {
                    if (pVar != null) {
                        observableInt2 = pVar.f48497h;
                    } else {
                        observableInt2 = null;
                    }
                    R(4, observableInt2);
                    if (observableInt2 != null) {
                        i5 = observableInt2.b;
                    } else {
                        i5 = 0;
                    }
                }
                if ((j2 & j4) == 0) {
                    str = str5;
                    str2 = str4;
                    gVar = gVar2;
                    i2 = 0;
                } else {
                    if (pVar != null) {
                        observableInt = pVar.f48498i;
                    } else {
                        observableInt = null;
                    }
                    R(5, observableInt);
                    if (observableInt != null) {
                        in.swiggy.android.dls.imageloading.g gVar5 = gVar2;
                        i2 = observableInt.b;
                        str = str5;
                        str2 = str4;
                        gVar = gVar5;
                    } else {
                        str = str5;
                        str2 = str4;
                        gVar = gVar2;
                        i2 = 0;
                    }
                }
            } else {
                j3 = 200;
            }
            if ((j2 & j5) == 0) {
                i5 = 0;
            } else {
                if (pVar != null) {
                    observableInt2 = pVar.f48497h;
                } else {
                    observableInt2 = null;
                }
                R(4, observableInt2);
                if (observableInt2 != null) {
                    i5 = observableInt2.b;
                } else {
                    i5 = 0;
                }
            }
            if ((j2 & j4) == 0) {
                str = str5;
                str2 = str4;
                gVar = gVar2;
                i2 = 0;
            } else {
                if (pVar != null) {
                    observableInt = pVar.f48498i;
                } else {
                    observableInt = null;
                }
                R(5, observableInt);
                if (observableInt != null) {
                    in.swiggy.android.dls.imageloading.g gVar6 = gVar2;
                    i2 = observableInt.b;
                    str = str5;
                    str2 = str4;
                    gVar = gVar6;
                } else {
                    str = str5;
                    str2 = str4;
                    gVar = gVar2;
                    i2 = 0;
                }
            }
        } else {
            j3 = 200;
            j4 = 224;
            j5 = 208;
            str = null;
            i2 = 0;
            str2 = null;
            gVar = null;
            hVar = null;
            i3 = 0;
            str3 = null;
            i4 = 0;
            i5 = 0;
        }
        if ((j2 & 193) != 0) {
            com.bumptech.glide.d.y0(this.w, str2);
        }
        if ((j2 & j4) != 0) {
            this.w.setTextColor(i2);
        }
        if ((j2 & j5) != 0) {
            kotlin.jvm.internal.m.d(this.w, i5);
        }
        if ((128 & j2) != 0) {
            com.facebook.appevents.c.o0(this.A, this.C);
        }
        if ((j2 & 192) != 0) {
            in.swiggy.android.instamart_widgets.di.a.u(this.B, gVar, hVar, str);
        }
        if ((j2 & 196) != 0) {
            com.bumptech.glide.d.y0(this.x, str3);
        }
        if ((j2 & j3) != 0) {
            this.x.setTextColor(i4);
        }
        if ((j2 & 194) != 0) {
            kotlin.jvm.internal.m.d(this.x, i3);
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
            this.D = 128L;
        }
        C();
    }
}
