package in.swiggy.android.mxn.databinding;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commonsui.utils.AssetType;
import in.swiggy.android.dls.DLSLottieAnimationView;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends m {
    public static final SparseIntArray D;
    public long C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.mediaAnchorTop, 4);
        sparseIntArray.put(in.swiggy.android.mxn.k.mediaAnchorEnd, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public n(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, D);
        ImageButton imageButton = (ImageButton) objArrX[3];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[2];
        super(gVar, view, imageButton, appCompatImageView, constraintLayout, dLSLottieAnimationView);
        this.C = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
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
        if (126 != i2) {
            return false;
        }
        Z((in.swiggy.android.mxn.feature.floatingwidget.viewmodel.e) obj);
        return true;
    }

    @Override // in.swiggy.android.mxn.databinding.m
    public final void Z(in.swiggy.android.mxn.feature.floatingwidget.viewmodel.e eVar) {
        this.A = eVar;
        synchronized (this) {
            this.C |= 128;
        }
        c(126);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x011f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0125  */
    /* JADX WARN: Code duplicated, block: B:44:0x012c  */
    /* JADX WARN: Code duplicated, block: B:45:0x012f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0139 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x013b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0140  */
    /* JADX WARN: Code duplicated, block: B:55:0x0148  */
    /* JADX WARN: Code duplicated, block: B:56:0x014b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0154 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0156  */
    /* JADX WARN: Code duplicated, block: B:63:0x015b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0163  */
    /* JADX WARN: Code duplicated, block: B:67:0x0168  */
    /* JADX WARN: Code duplicated, block: B:70:0x0170 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0172  */
    /* JADX WARN: Code duplicated, block: B:72:0x0175  */
    /* JADX WARN: Code duplicated, block: B:75:0x017c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0183  */
    /* JADX WARN: Code duplicated, block: B:79:0x018a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x018c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0191  */
    /* JADX WARN: Code duplicated, block: B:85:0x0199  */
    /* JADX WARN: Code duplicated, block: B:86:0x019c  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:92:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:97:0x01d5  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        float f2;
        float f3;
        int i2;
        boolean z;
        boolean z2;
        int i3;
        int i4;
        in.swiggy.android.mxn.feature.floatingwidget.viewmodel.b bVar;
        in.swiggy.android.mxn.feature.floatingwidget.viewmodel.b bVar2;
        String str;
        in.swiggy.android.dls.imageloading.h hVar;
        in.swiggy.android.dls.imageloading.g gVar;
        in.swiggy.android.mxn.feature.floatingwidget.viewmodel.d dVar;
        String str2;
        Map map;
        boolean z3;
        String str3;
        int i5;
        int i6;
        Drawable drawable;
        String str4;
        in.swiggy.android.mxn.feature.floatingwidget.viewmodel.d dVar2;
        float f4;
        in.swiggy.android.dls.imageloading.g gVar2;
        String str5;
        in.swiggy.android.mxn.feature.floatingwidget.viewmodel.b bVar3;
        int i7;
        Map map2;
        boolean z4;
        boolean z5;
        boolean z6;
        String str6;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean;
        ObservableField observableField;
        ObservableFloat observableFloat;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        float fFloatValue;
        float fFloatValue2;
        int i8;
        int iIntValue;
        in.swiggy.android.mxn.feature.floatingwidget.viewmodel.b bVar4;
        in.swiggy.android.mxn.feature.floatingwidget.viewmodel.b bVar5;
        in.swiggy.android.mxn.feature.floatingwidget.datamodel.a aVar;
        String str7;
        in.swiggy.android.mxn.feature.floatingwidget.viewmodel.d dVar3;
        in.swiggy.android.mxn.feature.floatingwidget.viewmodel.d dVar4;
        Drawable drawable2;
        int iIntValue2;
        int i9;
        in.swiggy.android.dls.imageloading.e eVar;
        String str8;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.mxn.feature.floatingwidget.viewmodel.e eVar2 = this.A;
        long j8 = 511 & j2;
        float f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j8 != 0) {
            if ((j2 & 384) != 0) {
                if (eVar2 != null) {
                    bVar5 = eVar2.r;
                    bVar4 = eVar2.q;
                    j3 = 448;
                    aVar = eVar2.b;
                    str7 = eVar2.f58866i;
                    j4 = 416;
                    fFloatValue = ((Number) eVar2.n.getF87262a()).floatValue();
                    dVar3 = eVar2.u;
                    j5 = 400;
                    dVar4 = eVar2.t;
                    drawable2 = eVar2.f58864g;
                    j6 = 392;
                    iIntValue2 = ((Number) eVar2.f58868k.getF87262a()).intValue();
                    i9 = eVar2.f58869l;
                    j7 = 386;
                    fFloatValue2 = ((Number) eVar2.o.getF87262a()).floatValue();
                    iIntValue = ((Number) eVar2.f58867j.getF87262a()).intValue();
                    i8 = eVar2.f58870m;
                } else {
                    j3 = 448;
                    j4 = 416;
                    j5 = 400;
                    j6 = 392;
                    j7 = 386;
                    fFloatValue = 0.0f;
                    fFloatValue2 = 0.0f;
                    i8 = 0;
                    iIntValue = 0;
                    bVar4 = null;
                    bVar5 = null;
                    aVar = null;
                    str7 = null;
                    dVar3 = null;
                    dVar4 = null;
                    drawable2 = null;
                    iIntValue2 = 0;
                    i9 = 0;
                }
                if (aVar != null) {
                    eVar = aVar.f58842f;
                    str8 = aVar.f58843g;
                } else {
                    eVar = null;
                    str8 = null;
                }
                i7 = i8;
                if (eVar != null) {
                    in.swiggy.android.dls.imageloading.g gVar3 = eVar.f45174c;
                    String str9 = eVar.f45173a;
                    in.swiggy.android.dls.imageloading.h hVar2 = eVar.b;
                    str5 = str9;
                    gVar2 = gVar3;
                    f3 = fFloatValue2;
                    i6 = i9;
                    i3 = iIntValue2;
                    drawable = drawable2;
                    dVar = dVar4;
                    dVar2 = dVar3;
                    f4 = fFloatValue;
                    str4 = str7;
                    str3 = str8;
                    bVar3 = bVar5;
                    bVar = bVar4;
                    i4 = iIntValue;
                    hVar = hVar2;
                } else {
                    f3 = fFloatValue2;
                    gVar2 = null;
                    str5 = null;
                    i6 = i9;
                    i3 = iIntValue2;
                    drawable = drawable2;
                    dVar = dVar4;
                    dVar2 = dVar3;
                    f4 = fFloatValue;
                    str4 = str7;
                    str3 = str8;
                    bVar3 = bVar5;
                    bVar = bVar4;
                    i4 = iIntValue;
                    hVar = null;
                }
            } else {
                j2 = j2;
                j3 = 448;
                j4 = 416;
                j5 = 400;
                j6 = 392;
                j7 = 386;
                f4 = 0.0f;
                f3 = 0.0f;
                gVar2 = null;
                str5 = null;
                hVar = null;
                i4 = 0;
                bVar = null;
                bVar3 = null;
                str3 = null;
                str4 = null;
                dVar2 = null;
                dVar = null;
                drawable = null;
                i3 = 0;
                i6 = 0;
                i7 = 0;
            }
            if ((j2 & 388) != 0) {
                gVar = gVar2;
                in.swiggy.android.widget.multisizemxn.item.d dVar5 = eVar2 != null ? (in.swiggy.android.widget.multisizemxn.item.d) eVar2.v.getF87262a() : null;
                ObservableField observableField2 = dVar5 != null ? dVar5.f75923i : null;
                str = str5;
                R(2, observableField2);
                map2 = observableField2 != null ? (Map) observableField2.e() : null;
                if ((j2 & 385) != 0) {
                    if (eVar2 != null) {
                        observableBoolean3 = eVar2.f58860c;
                    } else {
                        observableBoolean3 = null;
                    }
                    map = map2;
                    z4 = false;
                    R(0, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z5 = observableBoolean3.b;
                    }
                    if ((j2 & j7) != 0) {
                        if (eVar2 != null) {
                            observableBoolean2 = eVar2.f58862e;
                        } else {
                            observableBoolean2 = null;
                        }
                        z3 = z5;
                        R(1, observableBoolean2);
                        z6 = observableBoolean2 != null ? observableBoolean2.b : false;
                        if ((j2 & j6) != 0) {
                            if (eVar2 != null) {
                                observableFloat = eVar2.x;
                            } else {
                                observableFloat = null;
                            }
                            z2 = z6;
                            R(3, observableFloat);
                            if (observableFloat != null) {
                                f5 = observableFloat.b;
                            }
                        } else {
                            z2 = z6;
                        }
                        if ((j2 & j5) == 0) {
                            str6 = null;
                        } else {
                            if (eVar2 != null) {
                                observableField = eVar2.p;
                            } else {
                                observableField = null;
                            }
                            R(4, observableField);
                            if (observableField != null) {
                                str6 = (String) observableField.e();
                            } else {
                                str6 = null;
                            }
                        }
                        if ((j2 & j4) != 0) {
                            if (eVar2 != null) {
                                observableBoolean = eVar2.f58861d;
                            } else {
                                observableBoolean = null;
                            }
                            str2 = str6;
                            R(5, observableBoolean);
                            z = observableBoolean != null ? observableBoolean.b : false;
                            if ((j2 & j3) == 0) {
                                f2 = f4;
                                bVar2 = bVar3;
                                i2 = 0;
                            } else {
                                if (eVar2 != null) {
                                    observableInt = eVar2.f58863f;
                                } else {
                                    observableInt = null;
                                }
                                R(6, observableInt);
                                if (observableInt != null) {
                                    i2 = observableInt.b;
                                    f2 = f4;
                                    bVar2 = bVar3;
                                } else {
                                    f2 = f4;
                                    bVar2 = bVar3;
                                    i2 = 0;
                                }
                            }
                            i5 = i7;
                        } else {
                            str2 = str6;
                        }
                        if ((j2 & j3) == 0) {
                            f2 = f4;
                            bVar2 = bVar3;
                            i2 = 0;
                        } else {
                            if (eVar2 != null) {
                                observableInt = eVar2.f58863f;
                            } else {
                                observableInt = null;
                            }
                            R(6, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                f2 = f4;
                                bVar2 = bVar3;
                            } else {
                                f2 = f4;
                                bVar2 = bVar3;
                                i2 = 0;
                            }
                        }
                        i5 = i7;
                    } else {
                        z3 = z5;
                    }
                    if ((j2 & j6) != 0) {
                        if (eVar2 != null) {
                            observableFloat = eVar2.x;
                        } else {
                            observableFloat = null;
                        }
                        z2 = z6;
                        R(3, observableFloat);
                        if (observableFloat != null) {
                            f5 = observableFloat.b;
                        }
                    } else {
                        z2 = z6;
                    }
                    if ((j2 & j5) == 0) {
                        str6 = null;
                    } else {
                        if (eVar2 != null) {
                            observableField = eVar2.p;
                        } else {
                            observableField = null;
                        }
                        R(4, observableField);
                        if (observableField != null) {
                            str6 = (String) observableField.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (eVar2 != null) {
                            observableBoolean = eVar2.f58861d;
                        } else {
                            observableBoolean = null;
                        }
                        str2 = str6;
                        R(5, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & j3) == 0) {
                            f2 = f4;
                            bVar2 = bVar3;
                            i2 = 0;
                        } else {
                            if (eVar2 != null) {
                                observableInt = eVar2.f58863f;
                            } else {
                                observableInt = null;
                            }
                            R(6, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                f2 = f4;
                                bVar2 = bVar3;
                            } else {
                                f2 = f4;
                                bVar2 = bVar3;
                                i2 = 0;
                            }
                        }
                        i5 = i7;
                    } else {
                        str2 = str6;
                    }
                    if ((j2 & j3) == 0) {
                        f2 = f4;
                        bVar2 = bVar3;
                        i2 = 0;
                    } else {
                        if (eVar2 != null) {
                            observableInt = eVar2.f58863f;
                        } else {
                            observableInt = null;
                        }
                        R(6, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            f2 = f4;
                            bVar2 = bVar3;
                        } else {
                            f2 = f4;
                            bVar2 = bVar3;
                            i2 = 0;
                        }
                    }
                    i5 = i7;
                } else {
                    map = map2;
                    z4 = false;
                }
                z5 = z4;
                if ((j2 & j7) != 0) {
                    if (eVar2 != null) {
                        observableBoolean2 = eVar2.f58862e;
                    } else {
                        observableBoolean2 = null;
                    }
                    z3 = z5;
                    R(1, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j2 & j6) != 0) {
                        if (eVar2 != null) {
                            observableFloat = eVar2.x;
                        } else {
                            observableFloat = null;
                        }
                        z2 = z6;
                        R(3, observableFloat);
                        if (observableFloat != null) {
                            f5 = observableFloat.b;
                        }
                    } else {
                        z2 = z6;
                    }
                    if ((j2 & j5) == 0) {
                        str6 = null;
                    } else {
                        if (eVar2 != null) {
                            observableField = eVar2.p;
                        } else {
                            observableField = null;
                        }
                        R(4, observableField);
                        if (observableField != null) {
                            str6 = (String) observableField.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (eVar2 != null) {
                            observableBoolean = eVar2.f58861d;
                        } else {
                            observableBoolean = null;
                        }
                        str2 = str6;
                        R(5, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & j3) == 0) {
                            f2 = f4;
                            bVar2 = bVar3;
                            i2 = 0;
                        } else {
                            if (eVar2 != null) {
                                observableInt = eVar2.f58863f;
                            } else {
                                observableInt = null;
                            }
                            R(6, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                f2 = f4;
                                bVar2 = bVar3;
                            } else {
                                f2 = f4;
                                bVar2 = bVar3;
                                i2 = 0;
                            }
                        }
                        i5 = i7;
                    } else {
                        str2 = str6;
                    }
                    if ((j2 & j3) == 0) {
                        f2 = f4;
                        bVar2 = bVar3;
                        i2 = 0;
                    } else {
                        if (eVar2 != null) {
                            observableInt = eVar2.f58863f;
                        } else {
                            observableInt = null;
                        }
                        R(6, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            f2 = f4;
                            bVar2 = bVar3;
                        } else {
                            f2 = f4;
                            bVar2 = bVar3;
                            i2 = 0;
                        }
                    }
                    i5 = i7;
                } else {
                    z3 = z5;
                }
                if ((j2 & j6) != 0) {
                    if (eVar2 != null) {
                        observableFloat = eVar2.x;
                    } else {
                        observableFloat = null;
                    }
                    z2 = z6;
                    R(3, observableFloat);
                    if (observableFloat != null) {
                        f5 = observableFloat.b;
                    }
                } else {
                    z2 = z6;
                }
                if ((j2 & j5) == 0) {
                    str6 = null;
                } else {
                    if (eVar2 != null) {
                        observableField = eVar2.p;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    if (observableField != null) {
                        str6 = (String) observableField.e();
                    } else {
                        str6 = null;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (eVar2 != null) {
                        observableBoolean = eVar2.f58861d;
                    } else {
                        observableBoolean = null;
                    }
                    str2 = str6;
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & j3) == 0) {
                        f2 = f4;
                        bVar2 = bVar3;
                        i2 = 0;
                    } else {
                        if (eVar2 != null) {
                            observableInt = eVar2.f58863f;
                        } else {
                            observableInt = null;
                        }
                        R(6, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            f2 = f4;
                            bVar2 = bVar3;
                        } else {
                            f2 = f4;
                            bVar2 = bVar3;
                            i2 = 0;
                        }
                    }
                    i5 = i7;
                } else {
                    str2 = str6;
                }
                if ((j2 & j3) == 0) {
                    f2 = f4;
                    bVar2 = bVar3;
                    i2 = 0;
                } else {
                    if (eVar2 != null) {
                        observableInt = eVar2.f58863f;
                    } else {
                        observableInt = null;
                    }
                    R(6, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        f2 = f4;
                        bVar2 = bVar3;
                    } else {
                        f2 = f4;
                        bVar2 = bVar3;
                        i2 = 0;
                    }
                }
                i5 = i7;
            } else {
                gVar = gVar2;
                str = str5;
            }
            if ((j2 & 385) != 0) {
                if (eVar2 != null) {
                    observableBoolean3 = eVar2.f58860c;
                } else {
                    observableBoolean3 = null;
                }
                map = map2;
                z4 = false;
                R(0, observableBoolean3);
                if (observableBoolean3 != null) {
                    z5 = observableBoolean3.b;
                }
                if ((j2 & j7) != 0) {
                    if (eVar2 != null) {
                        observableBoolean2 = eVar2.f58862e;
                    } else {
                        observableBoolean2 = null;
                    }
                    z3 = z5;
                    R(1, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j2 & j6) != 0) {
                        if (eVar2 != null) {
                            observableFloat = eVar2.x;
                        } else {
                            observableFloat = null;
                        }
                        z2 = z6;
                        R(3, observableFloat);
                        if (observableFloat != null) {
                            f5 = observableFloat.b;
                        }
                    } else {
                        z2 = z6;
                    }
                    if ((j2 & j5) == 0) {
                        str6 = null;
                    } else {
                        if (eVar2 != null) {
                            observableField = eVar2.p;
                        } else {
                            observableField = null;
                        }
                        R(4, observableField);
                        if (observableField != null) {
                            str6 = (String) observableField.e();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (eVar2 != null) {
                            observableBoolean = eVar2.f58861d;
                        } else {
                            observableBoolean = null;
                        }
                        str2 = str6;
                        R(5, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j2 & j3) == 0) {
                            f2 = f4;
                            bVar2 = bVar3;
                            i2 = 0;
                        } else {
                            if (eVar2 != null) {
                                observableInt = eVar2.f58863f;
                            } else {
                                observableInt = null;
                            }
                            R(6, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                f2 = f4;
                                bVar2 = bVar3;
                            } else {
                                f2 = f4;
                                bVar2 = bVar3;
                                i2 = 0;
                            }
                        }
                        i5 = i7;
                    } else {
                        str2 = str6;
                    }
                    if ((j2 & j3) == 0) {
                        f2 = f4;
                        bVar2 = bVar3;
                        i2 = 0;
                    } else {
                        if (eVar2 != null) {
                            observableInt = eVar2.f58863f;
                        } else {
                            observableInt = null;
                        }
                        R(6, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            f2 = f4;
                            bVar2 = bVar3;
                        } else {
                            f2 = f4;
                            bVar2 = bVar3;
                            i2 = 0;
                        }
                    }
                    i5 = i7;
                } else {
                    z3 = z5;
                }
                if ((j2 & j6) != 0) {
                    if (eVar2 != null) {
                        observableFloat = eVar2.x;
                    } else {
                        observableFloat = null;
                    }
                    z2 = z6;
                    R(3, observableFloat);
                    if (observableFloat != null) {
                        f5 = observableFloat.b;
                    }
                } else {
                    z2 = z6;
                }
                if ((j2 & j5) == 0) {
                    str6 = null;
                } else {
                    if (eVar2 != null) {
                        observableField = eVar2.p;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    if (observableField != null) {
                        str6 = (String) observableField.e();
                    } else {
                        str6 = null;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (eVar2 != null) {
                        observableBoolean = eVar2.f58861d;
                    } else {
                        observableBoolean = null;
                    }
                    str2 = str6;
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & j3) == 0) {
                        f2 = f4;
                        bVar2 = bVar3;
                        i2 = 0;
                    } else {
                        if (eVar2 != null) {
                            observableInt = eVar2.f58863f;
                        } else {
                            observableInt = null;
                        }
                        R(6, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            f2 = f4;
                            bVar2 = bVar3;
                        } else {
                            f2 = f4;
                            bVar2 = bVar3;
                            i2 = 0;
                        }
                    }
                    i5 = i7;
                } else {
                    str2 = str6;
                }
                if ((j2 & j3) == 0) {
                    f2 = f4;
                    bVar2 = bVar3;
                    i2 = 0;
                } else {
                    if (eVar2 != null) {
                        observableInt = eVar2.f58863f;
                    } else {
                        observableInt = null;
                    }
                    R(6, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        f2 = f4;
                        bVar2 = bVar3;
                    } else {
                        f2 = f4;
                        bVar2 = bVar3;
                        i2 = 0;
                    }
                }
                i5 = i7;
            } else {
                map = map2;
                z4 = false;
            }
            z5 = z4;
            if ((j2 & j7) != 0) {
                if (eVar2 != null) {
                    observableBoolean2 = eVar2.f58862e;
                } else {
                    observableBoolean2 = null;
                }
                z3 = z5;
                R(1, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j2 & j6) != 0) {
                    if (eVar2 != null) {
                        observableFloat = eVar2.x;
                    } else {
                        observableFloat = null;
                    }
                    z2 = z6;
                    R(3, observableFloat);
                    if (observableFloat != null) {
                        f5 = observableFloat.b;
                    }
                } else {
                    z2 = z6;
                }
                if ((j2 & j5) == 0) {
                    str6 = null;
                } else {
                    if (eVar2 != null) {
                        observableField = eVar2.p;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    if (observableField != null) {
                        str6 = (String) observableField.e();
                    } else {
                        str6 = null;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (eVar2 != null) {
                        observableBoolean = eVar2.f58861d;
                    } else {
                        observableBoolean = null;
                    }
                    str2 = str6;
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j2 & j3) == 0) {
                        f2 = f4;
                        bVar2 = bVar3;
                        i2 = 0;
                    } else {
                        if (eVar2 != null) {
                            observableInt = eVar2.f58863f;
                        } else {
                            observableInt = null;
                        }
                        R(6, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            f2 = f4;
                            bVar2 = bVar3;
                        } else {
                            f2 = f4;
                            bVar2 = bVar3;
                            i2 = 0;
                        }
                    }
                    i5 = i7;
                } else {
                    str2 = str6;
                }
                if ((j2 & j3) == 0) {
                    f2 = f4;
                    bVar2 = bVar3;
                    i2 = 0;
                } else {
                    if (eVar2 != null) {
                        observableInt = eVar2.f58863f;
                    } else {
                        observableInt = null;
                    }
                    R(6, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        f2 = f4;
                        bVar2 = bVar3;
                    } else {
                        f2 = f4;
                        bVar2 = bVar3;
                        i2 = 0;
                    }
                }
                i5 = i7;
            } else {
                z3 = z5;
            }
            if ((j2 & j6) != 0) {
                if (eVar2 != null) {
                    observableFloat = eVar2.x;
                } else {
                    observableFloat = null;
                }
                z2 = z6;
                R(3, observableFloat);
                if (observableFloat != null) {
                    f5 = observableFloat.b;
                }
            } else {
                z2 = z6;
            }
            if ((j2 & j5) == 0) {
                str6 = null;
            } else {
                if (eVar2 != null) {
                    observableField = eVar2.p;
                } else {
                    observableField = null;
                }
                R(4, observableField);
                if (observableField != null) {
                    str6 = (String) observableField.e();
                } else {
                    str6 = null;
                }
            }
            if ((j2 & j4) != 0) {
                if (eVar2 != null) {
                    observableBoolean = eVar2.f58861d;
                } else {
                    observableBoolean = null;
                }
                str2 = str6;
                R(5, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j2 & j3) == 0) {
                    f2 = f4;
                    bVar2 = bVar3;
                    i2 = 0;
                } else {
                    if (eVar2 != null) {
                        observableInt = eVar2.f58863f;
                    } else {
                        observableInt = null;
                    }
                    R(6, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        f2 = f4;
                        bVar2 = bVar3;
                    } else {
                        f2 = f4;
                        bVar2 = bVar3;
                        i2 = 0;
                    }
                }
                i5 = i7;
            } else {
                str2 = str6;
            }
            if ((j2 & j3) == 0) {
                f2 = f4;
                bVar2 = bVar3;
                i2 = 0;
            } else {
                if (eVar2 != null) {
                    observableInt = eVar2.f58863f;
                } else {
                    observableInt = null;
                }
                R(6, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                    f2 = f4;
                    bVar2 = bVar3;
                } else {
                    f2 = f4;
                    bVar2 = bVar3;
                    i2 = 0;
                }
            }
            i5 = i7;
        } else {
            j2 = j2;
            j3 = 448;
            j4 = 416;
            j5 = 400;
            j6 = 392;
            j7 = 386;
            f5 = 0.0f;
            f2 = 0.0f;
            f3 = 0.0f;
            i2 = 0;
            z = false;
            z2 = false;
            i3 = 0;
            i4 = 0;
            bVar = null;
            bVar2 = null;
            str = null;
            hVar = null;
            gVar = null;
            dVar = null;
            str2 = null;
            map = null;
            z3 = false;
            str3 = null;
            i5 = 0;
            i6 = 0;
            drawable = null;
            str4 = null;
            dVar2 = null;
        }
        if ((j2 & 384) != 0) {
            kotlin.jvm.internal.m.i0(this.w, f3);
            kotlin.jvm.internal.m.e0(this.w, f2);
            this.w.setOnClickListener(bVar);
            this.x.setOnClickListener(bVar2);
            com.facebook.appevents.c.k0(this.x, i3);
            com.facebook.appevents.c.l0(this.x, i4);
            AppCompatImageView appCompatImageView = this.x;
            appCompatImageView.getClass();
            if (str != null && hVar != null && gVar != null && com.facebook.appevents.j.C(Boolean.valueOf(TextUtils.isEmpty(str))) && dVar != null) {
                String strB = hVar.b(appCompatImageView.getLayoutParams().height, appCompatImageView.getLayoutParams().width, str);
                dVar.a(AssetType.IMAGE, strB, in.swiggy.android.commonsui.utils.d.f32564d);
                gVar.a(strB, appCompatImageView, new in.swiggy.android.web.intentChooser.b(20, dVar, strB));
            }
            this.z.setOnClickListener(bVar2);
            com.facebook.appevents.c.k0(this.z, i3);
            com.facebook.appevents.c.l0(this.z, i4);
            in.swiggy.android.commonsui.bindingadapters.u.v(this.z, str3, i5, i6, drawable, str4, null, null, null, null, dVar2, Boolean.TRUE);
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.d(this.w, i2);
        }
        if ((j2 & j5) != 0) {
            com.google.android.play.core.splitinstall.l.K(this.w, str2, BucketKey$BucketKeyValue.PASSIVE);
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.z0(this.x, z);
        }
        if ((j2 & j6) != 0) {
            in.swiggy.android.network.interceptors.v.A(this.y, f5);
        }
        if ((j2 & j7) != 0) {
            com.facebook.appevents.c.z0(this.z, z2);
        }
        if ((j2 & 385) != 0) {
            this.z.setIsInForeground(z3);
        }
        if ((j2 & 388) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.x(this.z, map);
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
