package in.swiggy.android.commonapp.databinding;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import kotlin.Unit;

/* JADX INFO: loaded from: classes4.dex */
public final class e3 extends d3 implements in.swiggy.android.commonapp.generated.callback.a {
    public static final SparseIntArray F;
    public final ConstraintLayout A;
    public final AppCompatImageView B;
    public final ImageCard C;
    public final com.example.widget_inline_filters.databinding.b D;
    public long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.card_icon, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e3(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, F);
        super(gVar, view, (TextView) objArrX[2], (TextView) objArrX[1]);
        this.E = -1L;
        this.w.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.A = constraintLayout;
        constraintLayout.setTag(null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        this.B = appCompatImageView;
        appCompatImageView.setTag(null);
        ImageCard imageCard = (ImageCard) objArrX[4];
        this.C = imageCard;
        imageCard.setTag(null);
        this.x.setTag(null);
        K(view);
        this.D = new com.example.widget_inline_filters.databinding.b(this, 21);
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
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 16;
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
            this.E |= 32;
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

    @Override // in.swiggy.android.commonapp.databinding.d3
    public final void Z(in.swiggy.android.feature.dbbpopup.view.viewmodel.p pVar) {
        this.y = pVar;
        synchronized (this) {
            this.E |= 64;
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

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:35:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0074  */
    /* JADX WARN: Code duplicated, block: B:41:0x007c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:46:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x008e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x0098  */
    /* JADX WARN: Code duplicated, block: B:52:0x009b  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d1  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        in.swiggy.android.dls.imageloading.g gVar;
        String str2;
        in.swiggy.android.dls.imageloading.h hVar;
        String str3;
        String str4;
        in.swiggy.android.dls.imageloading.g gVar2;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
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
                str2 = null;
                hVar = null;
            } else {
                gVar2 = pVar.f48501l;
                j4 = 224;
                str2 = pVar.f48499j;
                hVar = pVar.f48500k;
            }
            if ((j2 & 194) != 0) {
                j5 = 208;
                ObservableInt observableInt4 = pVar != null ? pVar.f48495f : null;
                R(1, observableInt4);
                if (observableInt4 != null) {
                    i3 = observableInt4.b;
                }
                if ((j2 & 196) != 0) {
                    if (pVar != null) {
                        observableField = pVar.f48493d;
                    } else {
                        observableField = null;
                    }
                    j6 = 200;
                    R(2, observableField);
                    str3 = observableField != null ? (String) observableField.e() : null;
                    if ((j2 & j6) == 0) {
                        i4 = 0;
                    } else {
                        if (pVar != null) {
                            observableInt3 = pVar.f48494e;
                        } else {
                            observableInt3 = null;
                        }
                        R(3, observableInt3);
                        if (observableInt3 != null) {
                            i4 = observableInt3.b;
                        } else {
                            i4 = 0;
                        }
                    }
                    if ((j2 & j5) != 0) {
                        if (pVar != null) {
                            observableInt2 = pVar.f48497h;
                        } else {
                            observableInt2 = null;
                        }
                        j3 = 196;
                        R(4, observableInt2);
                        if (observableInt2 != null) {
                            i5 = observableInt2.b;
                        }
                        if ((j2 & j4) == 0) {
                            String str5 = str4;
                            gVar = gVar2;
                            str = str5;
                            i2 = 0;
                        } else {
                            if (pVar != null) {
                                observableInt = pVar.f48498i;
                            } else {
                                observableInt = null;
                            }
                            R(5, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                String str6 = str4;
                                gVar = gVar2;
                                str = str6;
                            } else {
                                String str7 = str4;
                                gVar = gVar2;
                                str = str7;
                                i2 = 0;
                            }
                        }
                    } else {
                        j3 = 196;
                    }
                    i5 = 0;
                    if ((j2 & j4) == 0) {
                        String str8 = str4;
                        gVar = gVar2;
                        str = str8;
                        i2 = 0;
                    } else {
                        if (pVar != null) {
                            observableInt = pVar.f48498i;
                        } else {
                            observableInt = null;
                        }
                        R(5, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            String str9 = str4;
                            gVar = gVar2;
                            str = str9;
                        } else {
                            String str10 = str4;
                            gVar = gVar2;
                            str = str10;
                            i2 = 0;
                        }
                    }
                } else {
                    j6 = 200;
                }
                if ((j2 & j6) == 0) {
                    i4 = 0;
                } else {
                    if (pVar != null) {
                        observableInt3 = pVar.f48494e;
                    } else {
                        observableInt3 = null;
                    }
                    R(3, observableInt3);
                    if (observableInt3 != null) {
                        i4 = observableInt3.b;
                    } else {
                        i4 = 0;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (pVar != null) {
                        observableInt2 = pVar.f48497h;
                    } else {
                        observableInt2 = null;
                    }
                    j3 = 196;
                    R(4, observableInt2);
                    if (observableInt2 != null) {
                        i5 = observableInt2.b;
                    }
                    if ((j2 & j4) == 0) {
                        String str11 = str4;
                        gVar = gVar2;
                        str = str11;
                        i2 = 0;
                    } else {
                        if (pVar != null) {
                            observableInt = pVar.f48498i;
                        } else {
                            observableInt = null;
                        }
                        R(5, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            String str12 = str4;
                            gVar = gVar2;
                            str = str12;
                        } else {
                            String str13 = str4;
                            gVar = gVar2;
                            str = str13;
                            i2 = 0;
                        }
                    }
                } else {
                    j3 = 196;
                }
                i5 = 0;
                if ((j2 & j4) == 0) {
                    String str14 = str4;
                    gVar = gVar2;
                    str = str14;
                    i2 = 0;
                } else {
                    if (pVar != null) {
                        observableInt = pVar.f48498i;
                    } else {
                        observableInt = null;
                    }
                    R(5, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        String str15 = str4;
                        gVar = gVar2;
                        str = str15;
                    } else {
                        String str16 = str4;
                        gVar = gVar2;
                        str = str16;
                        i2 = 0;
                    }
                }
            } else {
                j5 = 208;
            }
            i3 = 0;
            if ((j2 & 196) != 0) {
                if (pVar != null) {
                    observableField = pVar.f48493d;
                } else {
                    observableField = null;
                }
                j6 = 200;
                R(2, observableField);
                if (observableField != null) {
                }
                if ((j2 & j6) == 0) {
                    i4 = 0;
                } else {
                    if (pVar != null) {
                        observableInt3 = pVar.f48494e;
                    } else {
                        observableInt3 = null;
                    }
                    R(3, observableInt3);
                    if (observableInt3 != null) {
                        i4 = observableInt3.b;
                    } else {
                        i4 = 0;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (pVar != null) {
                        observableInt2 = pVar.f48497h;
                    } else {
                        observableInt2 = null;
                    }
                    j3 = 196;
                    R(4, observableInt2);
                    if (observableInt2 != null) {
                        i5 = observableInt2.b;
                    }
                    if ((j2 & j4) == 0) {
                        String str17 = str4;
                        gVar = gVar2;
                        str = str17;
                        i2 = 0;
                    } else {
                        if (pVar != null) {
                            observableInt = pVar.f48498i;
                        } else {
                            observableInt = null;
                        }
                        R(5, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            String str18 = str4;
                            gVar = gVar2;
                            str = str18;
                        } else {
                            String str19 = str4;
                            gVar = gVar2;
                            str = str19;
                            i2 = 0;
                        }
                    }
                } else {
                    j3 = 196;
                }
                i5 = 0;
                if ((j2 & j4) == 0) {
                    String str110 = str4;
                    gVar = gVar2;
                    str = str110;
                    i2 = 0;
                } else {
                    if (pVar != null) {
                        observableInt = pVar.f48498i;
                    } else {
                        observableInt = null;
                    }
                    R(5, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        String str111 = str4;
                        gVar = gVar2;
                        str = str111;
                    } else {
                        String str112 = str4;
                        gVar = gVar2;
                        str = str112;
                        i2 = 0;
                    }
                }
            } else {
                j6 = 200;
            }
            if ((j2 & j6) == 0) {
                i4 = 0;
            } else {
                if (pVar != null) {
                    observableInt3 = pVar.f48494e;
                } else {
                    observableInt3 = null;
                }
                R(3, observableInt3);
                if (observableInt3 != null) {
                    i4 = observableInt3.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & j5) != 0) {
                if (pVar != null) {
                    observableInt2 = pVar.f48497h;
                } else {
                    observableInt2 = null;
                }
                j3 = 196;
                R(4, observableInt2);
                if (observableInt2 != null) {
                    i5 = observableInt2.b;
                }
                if ((j2 & j4) == 0) {
                    String str113 = str4;
                    gVar = gVar2;
                    str = str113;
                    i2 = 0;
                } else {
                    if (pVar != null) {
                        observableInt = pVar.f48498i;
                    } else {
                        observableInt = null;
                    }
                    R(5, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        String str114 = str4;
                        gVar = gVar2;
                        str = str114;
                    } else {
                        String str115 = str4;
                        gVar = gVar2;
                        str = str115;
                        i2 = 0;
                    }
                }
            } else {
                j3 = 196;
            }
            i5 = 0;
            if ((j2 & j4) == 0) {
                String str116 = str4;
                gVar = gVar2;
                str = str116;
                i2 = 0;
            } else {
                if (pVar != null) {
                    observableInt = pVar.f48498i;
                } else {
                    observableInt = null;
                }
                R(5, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                    String str117 = str4;
                    gVar = gVar2;
                    str = str117;
                } else {
                    String str118 = str4;
                    gVar = gVar2;
                    str = str118;
                    i2 = 0;
                }
            }
        } else {
            j3 = 196;
            j4 = 224;
            j5 = 208;
            j6 = 200;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            str = null;
            gVar = null;
            str2 = null;
            hVar = null;
            str3 = null;
        }
        if ((j2 & 193) != 0) {
            com.bumptech.glide.d.y0(this.w, str);
        }
        if ((j2 & j4) != 0) {
            this.w.setTextColor(i2);
            TextView textView = this.w;
            textView.getClass();
            SpannableString spannableString = new SpannableString(textView.getText());
            spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            spannableString.setSpan(new ForegroundColorSpan(i2), 0, spannableString.length(), 33);
            textView.setText(spannableString);
            in.swiggy.android.widget.clustercard.di.a.G(this.B, i2);
        }
        if ((j2 & j5) != 0) {
            kotlin.jvm.internal.m.d(this.w, i5);
            kotlin.jvm.internal.m.d(this.B, i5);
        }
        if ((j2 & 128) != 0) {
            com.facebook.appevents.c.o0(this.A, this.D);
        }
        if ((j2 & 192) != 0) {
            in.swiggy.android.instamart_widgets.di.a.u(this.C, gVar, hVar, str2);
        }
        if ((j2 & j3) != 0) {
            com.bumptech.glide.d.y0(this.x, str3);
        }
        if ((j2 & j6) != 0) {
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
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 128L;
        }
        C();
    }
}
