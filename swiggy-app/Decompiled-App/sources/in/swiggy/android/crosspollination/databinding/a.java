package in.swiggy.android.crosspollination.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.g;
import androidx.databinding.z;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.exoplayer2.ui.AspectRatioFrameLayout;
import com.google.android.play.core.splitinstall.l;
import in.swiggy.android.commonsui.bindingadapters.u;
import in.swiggy.android.composer.feature.referral.ui.n;
import in.swiggy.android.crosspollination.f;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.imageloading.h;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends z {
    public static final /* synthetic */ int C = 0;
    public in.swiggy.android.crosspollination.feature.bottommediasheet.viewmodel.b A;
    public long B;
    public final ImageButton w;
    public final AspectRatioFrameLayout x;
    public final ImageCard y;
    public final DLSLottieAnimationView z;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(g gVar, View[] viewArr) {
        Object[] objArrY = z.y(gVar, viewArr, 4, null, null);
        View view = viewArr[0];
        ImageButton imageButton = (ImageButton) objArrY[3];
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) objArrY[0];
        ImageCard imageCard = (ImageCard) objArrY[1];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrY[2];
        super(6, view, gVar);
        this.w = imageButton;
        this.x = aspectRatioFrameLayout;
        this.y = imageCard;
        this.z = dLSLottieAnimationView;
        this.B = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        L(viewArr);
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
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 16;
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
            this.B |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.crosspollination.feature.bottommediasheet.viewmodel.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.crosspollination.feature.bottommediasheet.viewmodel.b bVar) {
        this.A = bVar;
        synchronized (this) {
            this.B |= 64;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0071  */
    /* JADX WARN: Code duplicated, block: B:35:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x0078  */
    /* JADX WARN: Code duplicated, block: B:39:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0082  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x009a  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:52:0x00af  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00be  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fa  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        float f2;
        h hVar;
        boolean z;
        boolean z2;
        int i2;
        in.swiggy.android.dls.imageloading.g gVar;
        String str;
        boolean z3;
        n nVar;
        int i3;
        f fVar;
        String str2;
        Drawable drawable;
        String str3;
        h hVar2;
        String str4;
        Drawable drawable2;
        int i4;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableField observableField;
        ObservableBoolean observableBoolean3;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.crosspollination.feature.bottommediasheet.viewmodel.b bVar = this.A;
        long j8 = 255 & j2;
        long j9 = 192;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j8 != 0) {
            if ((j2 & 193) != 0) {
                ObservableFloat observableFloat = bVar != null ? bVar.b : null;
                R(0, observableFloat);
                if (observableFloat != null) {
                    f3 = observableFloat.b;
                }
            }
            if ((j2 & 200) != 0) {
                if (bVar != null) {
                    drawable2 = bVar.f39155e;
                    observableField2 = bVar.f39157g;
                    str4 = bVar.f39156f;
                } else {
                    observableField2 = null;
                    str4 = null;
                    drawable2 = null;
                }
                j5 = 224;
                R(3, observableField2);
                e eVar = observableField2 != null ? (e) observableField2.e() : null;
                if (eVar != null) {
                    gVar = eVar.f45174c;
                    str = eVar.f45173a;
                    hVar2 = eVar.b;
                } else {
                    hVar2 = null;
                }
                if ((j2 & 194) != 0) {
                    j6 = 208;
                    if (bVar != null) {
                        observableBoolean3 = bVar.f39153c;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(1, observableBoolean3);
                    z3 = observableBoolean3 != null ? observableBoolean3.b : false;
                    if ((j2 & 192) != 0 || bVar == null) {
                        j7 = 196;
                        i4 = 0;
                        nVar = null;
                        i3 = 0;
                        fVar = null;
                    } else {
                        i4 = bVar.f39160j;
                        j7 = 196;
                        nVar = bVar.f39161k;
                        i3 = bVar.f39159i;
                        fVar = bVar.f39162l;
                    }
                    if ((j2 & j7) != 0) {
                        if (bVar != null) {
                            observableField = bVar.f39158h;
                        } else {
                            observableField = null;
                        }
                        j4 = 194;
                        R(2, observableField);
                        str2 = observableField != null ? (String) observableField.e() : null;
                        if ((j2 & j6) != 0) {
                            if (bVar != null) {
                                observableBoolean2 = bVar.f39154d;
                            } else {
                                observableBoolean2 = null;
                            }
                            j3 = j2;
                            R(4, observableBoolean2);
                            z = observableBoolean2 != null ? observableBoolean2.b : false;
                            if ((j3 & j5) == 0) {
                                hVar = hVar2;
                                str3 = str4;
                                drawable = drawable2;
                                i2 = i4;
                                f2 = f3;
                                z2 = false;
                            } else {
                                if (bVar != null) {
                                    observableBoolean = bVar.f39152a;
                                } else {
                                    observableBoolean = null;
                                }
                                R(5, observableBoolean);
                                if (observableBoolean != null) {
                                    z2 = observableBoolean.b;
                                    hVar = hVar2;
                                    str3 = str4;
                                    drawable = drawable2;
                                    i2 = i4;
                                    f2 = f3;
                                } else {
                                    hVar = hVar2;
                                    str3 = str4;
                                    drawable = drawable2;
                                    i2 = i4;
                                    f2 = f3;
                                    z2 = false;
                                }
                            }
                        } else {
                            j3 = j2;
                        }
                        if ((j3 & j5) == 0) {
                            hVar = hVar2;
                            str3 = str4;
                            drawable = drawable2;
                            i2 = i4;
                            f2 = f3;
                            z2 = false;
                        } else {
                            if (bVar != null) {
                                observableBoolean = bVar.f39152a;
                            } else {
                                observableBoolean = null;
                            }
                            R(5, observableBoolean);
                            if (observableBoolean != null) {
                                z2 = observableBoolean.b;
                                hVar = hVar2;
                                str3 = str4;
                                drawable = drawable2;
                                i2 = i4;
                                f2 = f3;
                            } else {
                                hVar = hVar2;
                                str3 = str4;
                                drawable = drawable2;
                                i2 = i4;
                                f2 = f3;
                                z2 = false;
                            }
                        }
                    } else {
                        j4 = 194;
                    }
                    if ((j2 & j6) != 0) {
                        if (bVar != null) {
                            observableBoolean2 = bVar.f39154d;
                        } else {
                            observableBoolean2 = null;
                        }
                        j3 = j2;
                        R(4, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j3 & j5) == 0) {
                            hVar = hVar2;
                            str3 = str4;
                            drawable = drawable2;
                            i2 = i4;
                            f2 = f3;
                            z2 = false;
                        } else {
                            if (bVar != null) {
                                observableBoolean = bVar.f39152a;
                            } else {
                                observableBoolean = null;
                            }
                            R(5, observableBoolean);
                            if (observableBoolean != null) {
                                z2 = observableBoolean.b;
                                hVar = hVar2;
                                str3 = str4;
                                drawable = drawable2;
                                i2 = i4;
                                f2 = f3;
                            } else {
                                hVar = hVar2;
                                str3 = str4;
                                drawable = drawable2;
                                i2 = i4;
                                f2 = f3;
                                z2 = false;
                            }
                        }
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j5) == 0) {
                        hVar = hVar2;
                        str3 = str4;
                        drawable = drawable2;
                        i2 = i4;
                        f2 = f3;
                        z2 = false;
                    } else {
                        if (bVar != null) {
                            observableBoolean = bVar.f39152a;
                        } else {
                            observableBoolean = null;
                        }
                        R(5, observableBoolean);
                        if (observableBoolean != null) {
                            z2 = observableBoolean.b;
                            hVar = hVar2;
                            str3 = str4;
                            drawable = drawable2;
                            i2 = i4;
                            f2 = f3;
                        } else {
                            hVar = hVar2;
                            str3 = str4;
                            drawable = drawable2;
                            i2 = i4;
                            f2 = f3;
                            z2 = false;
                        }
                    }
                } else {
                    j6 = 208;
                }
                if ((j2 & 192) != 0) {
                    j7 = 196;
                    i4 = 0;
                    nVar = null;
                    i3 = 0;
                    fVar = null;
                } else {
                    j7 = 196;
                    i4 = 0;
                    nVar = null;
                    i3 = 0;
                    fVar = null;
                }
                if ((j2 & j7) != 0) {
                    if (bVar != null) {
                        observableField = bVar.f39158h;
                    } else {
                        observableField = null;
                    }
                    j4 = 194;
                    R(2, observableField);
                    if (observableField != null) {
                    }
                    if ((j2 & j6) != 0) {
                        if (bVar != null) {
                            observableBoolean2 = bVar.f39154d;
                        } else {
                            observableBoolean2 = null;
                        }
                        j3 = j2;
                        R(4, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j3 & j5) == 0) {
                            hVar = hVar2;
                            str3 = str4;
                            drawable = drawable2;
                            i2 = i4;
                            f2 = f3;
                            z2 = false;
                        } else {
                            if (bVar != null) {
                                observableBoolean = bVar.f39152a;
                            } else {
                                observableBoolean = null;
                            }
                            R(5, observableBoolean);
                            if (observableBoolean != null) {
                                z2 = observableBoolean.b;
                                hVar = hVar2;
                                str3 = str4;
                                drawable = drawable2;
                                i2 = i4;
                                f2 = f3;
                            } else {
                                hVar = hVar2;
                                str3 = str4;
                                drawable = drawable2;
                                i2 = i4;
                                f2 = f3;
                                z2 = false;
                            }
                        }
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j5) == 0) {
                        hVar = hVar2;
                        str3 = str4;
                        drawable = drawable2;
                        i2 = i4;
                        f2 = f3;
                        z2 = false;
                    } else {
                        if (bVar != null) {
                            observableBoolean = bVar.f39152a;
                        } else {
                            observableBoolean = null;
                        }
                        R(5, observableBoolean);
                        if (observableBoolean != null) {
                            z2 = observableBoolean.b;
                            hVar = hVar2;
                            str3 = str4;
                            drawable = drawable2;
                            i2 = i4;
                            f2 = f3;
                        } else {
                            hVar = hVar2;
                            str3 = str4;
                            drawable = drawable2;
                            i2 = i4;
                            f2 = f3;
                            z2 = false;
                        }
                    }
                } else {
                    j4 = 194;
                }
                if ((j2 & j6) != 0) {
                    if (bVar != null) {
                        observableBoolean2 = bVar.f39154d;
                    } else {
                        observableBoolean2 = null;
                    }
                    j3 = j2;
                    R(4, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j3 & j5) == 0) {
                        hVar = hVar2;
                        str3 = str4;
                        drawable = drawable2;
                        i2 = i4;
                        f2 = f3;
                        z2 = false;
                    } else {
                        if (bVar != null) {
                            observableBoolean = bVar.f39152a;
                        } else {
                            observableBoolean = null;
                        }
                        R(5, observableBoolean);
                        if (observableBoolean != null) {
                            z2 = observableBoolean.b;
                            hVar = hVar2;
                            str3 = str4;
                            drawable = drawable2;
                            i2 = i4;
                            f2 = f3;
                        } else {
                            hVar = hVar2;
                            str3 = str4;
                            drawable = drawable2;
                            i2 = i4;
                            f2 = f3;
                            z2 = false;
                        }
                    }
                } else {
                    j3 = j2;
                }
                if ((j3 & j5) == 0) {
                    hVar = hVar2;
                    str3 = str4;
                    drawable = drawable2;
                    i2 = i4;
                    f2 = f3;
                    z2 = false;
                } else {
                    if (bVar != null) {
                        observableBoolean = bVar.f39152a;
                    } else {
                        observableBoolean = null;
                    }
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                        hVar = hVar2;
                        str3 = str4;
                        drawable = drawable2;
                        i2 = i4;
                        f2 = f3;
                    } else {
                        hVar = hVar2;
                        str3 = str4;
                        drawable = drawable2;
                        i2 = i4;
                        f2 = f3;
                        z2 = false;
                    }
                }
            } else {
                j5 = 224;
                hVar2 = null;
                str4 = null;
                drawable2 = null;
            }
            gVar = null;
            str = null;
            if ((j2 & 194) != 0) {
                j6 = 208;
                if (bVar != null) {
                    observableBoolean3 = bVar.f39153c;
                } else {
                    observableBoolean3 = null;
                }
                R(1, observableBoolean3);
                if (observableBoolean3 != null) {
                }
                if ((j2 & 192) != 0) {
                    j7 = 196;
                    i4 = 0;
                    nVar = null;
                    i3 = 0;
                    fVar = null;
                } else {
                    j7 = 196;
                    i4 = 0;
                    nVar = null;
                    i3 = 0;
                    fVar = null;
                }
                if ((j2 & j7) != 0) {
                    if (bVar != null) {
                        observableField = bVar.f39158h;
                    } else {
                        observableField = null;
                    }
                    j4 = 194;
                    R(2, observableField);
                    if (observableField != null) {
                    }
                    if ((j2 & j6) != 0) {
                        if (bVar != null) {
                            observableBoolean2 = bVar.f39154d;
                        } else {
                            observableBoolean2 = null;
                        }
                        j3 = j2;
                        R(4, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j3 & j5) == 0) {
                            hVar = hVar2;
                            str3 = str4;
                            drawable = drawable2;
                            i2 = i4;
                            f2 = f3;
                            z2 = false;
                        } else {
                            if (bVar != null) {
                                observableBoolean = bVar.f39152a;
                            } else {
                                observableBoolean = null;
                            }
                            R(5, observableBoolean);
                            if (observableBoolean != null) {
                                z2 = observableBoolean.b;
                                hVar = hVar2;
                                str3 = str4;
                                drawable = drawable2;
                                i2 = i4;
                                f2 = f3;
                            } else {
                                hVar = hVar2;
                                str3 = str4;
                                drawable = drawable2;
                                i2 = i4;
                                f2 = f3;
                                z2 = false;
                            }
                        }
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j5) == 0) {
                        hVar = hVar2;
                        str3 = str4;
                        drawable = drawable2;
                        i2 = i4;
                        f2 = f3;
                        z2 = false;
                    } else {
                        if (bVar != null) {
                            observableBoolean = bVar.f39152a;
                        } else {
                            observableBoolean = null;
                        }
                        R(5, observableBoolean);
                        if (observableBoolean != null) {
                            z2 = observableBoolean.b;
                            hVar = hVar2;
                            str3 = str4;
                            drawable = drawable2;
                            i2 = i4;
                            f2 = f3;
                        } else {
                            hVar = hVar2;
                            str3 = str4;
                            drawable = drawable2;
                            i2 = i4;
                            f2 = f3;
                            z2 = false;
                        }
                    }
                } else {
                    j4 = 194;
                }
                if ((j2 & j6) != 0) {
                    if (bVar != null) {
                        observableBoolean2 = bVar.f39154d;
                    } else {
                        observableBoolean2 = null;
                    }
                    j3 = j2;
                    R(4, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j3 & j5) == 0) {
                        hVar = hVar2;
                        str3 = str4;
                        drawable = drawable2;
                        i2 = i4;
                        f2 = f3;
                        z2 = false;
                    } else {
                        if (bVar != null) {
                            observableBoolean = bVar.f39152a;
                        } else {
                            observableBoolean = null;
                        }
                        R(5, observableBoolean);
                        if (observableBoolean != null) {
                            z2 = observableBoolean.b;
                            hVar = hVar2;
                            str3 = str4;
                            drawable = drawable2;
                            i2 = i4;
                            f2 = f3;
                        } else {
                            hVar = hVar2;
                            str3 = str4;
                            drawable = drawable2;
                            i2 = i4;
                            f2 = f3;
                            z2 = false;
                        }
                    }
                } else {
                    j3 = j2;
                }
                if ((j3 & j5) == 0) {
                    hVar = hVar2;
                    str3 = str4;
                    drawable = drawable2;
                    i2 = i4;
                    f2 = f3;
                    z2 = false;
                } else {
                    if (bVar != null) {
                        observableBoolean = bVar.f39152a;
                    } else {
                        observableBoolean = null;
                    }
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                        hVar = hVar2;
                        str3 = str4;
                        drawable = drawable2;
                        i2 = i4;
                        f2 = f3;
                    } else {
                        hVar = hVar2;
                        str3 = str4;
                        drawable = drawable2;
                        i2 = i4;
                        f2 = f3;
                        z2 = false;
                    }
                }
            } else {
                j6 = 208;
            }
            if ((j2 & 192) != 0) {
                j7 = 196;
                i4 = 0;
                nVar = null;
                i3 = 0;
                fVar = null;
            } else {
                j7 = 196;
                i4 = 0;
                nVar = null;
                i3 = 0;
                fVar = null;
            }
            if ((j2 & j7) != 0) {
                if (bVar != null) {
                    observableField = bVar.f39158h;
                } else {
                    observableField = null;
                }
                j4 = 194;
                R(2, observableField);
                if (observableField != null) {
                }
                if ((j2 & j6) != 0) {
                    if (bVar != null) {
                        observableBoolean2 = bVar.f39154d;
                    } else {
                        observableBoolean2 = null;
                    }
                    j3 = j2;
                    R(4, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j3 & j5) == 0) {
                        hVar = hVar2;
                        str3 = str4;
                        drawable = drawable2;
                        i2 = i4;
                        f2 = f3;
                        z2 = false;
                    } else {
                        if (bVar != null) {
                            observableBoolean = bVar.f39152a;
                        } else {
                            observableBoolean = null;
                        }
                        R(5, observableBoolean);
                        if (observableBoolean != null) {
                            z2 = observableBoolean.b;
                            hVar = hVar2;
                            str3 = str4;
                            drawable = drawable2;
                            i2 = i4;
                            f2 = f3;
                        } else {
                            hVar = hVar2;
                            str3 = str4;
                            drawable = drawable2;
                            i2 = i4;
                            f2 = f3;
                            z2 = false;
                        }
                    }
                } else {
                    j3 = j2;
                }
                if ((j3 & j5) == 0) {
                    hVar = hVar2;
                    str3 = str4;
                    drawable = drawable2;
                    i2 = i4;
                    f2 = f3;
                    z2 = false;
                } else {
                    if (bVar != null) {
                        observableBoolean = bVar.f39152a;
                    } else {
                        observableBoolean = null;
                    }
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                        hVar = hVar2;
                        str3 = str4;
                        drawable = drawable2;
                        i2 = i4;
                        f2 = f3;
                    } else {
                        hVar = hVar2;
                        str3 = str4;
                        drawable = drawable2;
                        i2 = i4;
                        f2 = f3;
                        z2 = false;
                    }
                }
            } else {
                j4 = 194;
            }
            if ((j2 & j6) != 0) {
                if (bVar != null) {
                    observableBoolean2 = bVar.f39154d;
                } else {
                    observableBoolean2 = null;
                }
                j3 = j2;
                R(4, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j3 & j5) == 0) {
                    hVar = hVar2;
                    str3 = str4;
                    drawable = drawable2;
                    i2 = i4;
                    f2 = f3;
                    z2 = false;
                } else {
                    if (bVar != null) {
                        observableBoolean = bVar.f39152a;
                    } else {
                        observableBoolean = null;
                    }
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                        hVar = hVar2;
                        str3 = str4;
                        drawable = drawable2;
                        i2 = i4;
                        f2 = f3;
                    } else {
                        hVar = hVar2;
                        str3 = str4;
                        drawable = drawable2;
                        i2 = i4;
                        f2 = f3;
                        z2 = false;
                    }
                }
            } else {
                j3 = j2;
            }
            if ((j3 & j5) == 0) {
                hVar = hVar2;
                str3 = str4;
                drawable = drawable2;
                i2 = i4;
                f2 = f3;
                z2 = false;
            } else {
                if (bVar != null) {
                    observableBoolean = bVar.f39152a;
                } else {
                    observableBoolean = null;
                }
                R(5, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                    hVar = hVar2;
                    str3 = str4;
                    drawable = drawable2;
                    i2 = i4;
                    f2 = f3;
                } else {
                    hVar = hVar2;
                    str3 = str4;
                    drawable = drawable2;
                    i2 = i4;
                    f2 = f3;
                    z2 = false;
                }
            }
        } else {
            j3 = j2;
            j9 = 192;
            j4 = 194;
            j5 = 224;
            j6 = 208;
            j7 = 196;
            f2 = 0.0f;
            hVar = null;
            z = false;
            z2 = false;
            i2 = 0;
            gVar = null;
            str = null;
            z3 = false;
            nVar = null;
            i3 = 0;
            fVar = null;
            str2 = null;
            drawable = null;
            str3 = null;
        }
        if ((j3 & j9) != 0) {
            com.facebook.appevents.c.o0(this.w, nVar);
            m.d(this.w, i2);
            ImageButton imageButton = this.w;
            imageButton.getClass();
            ViewGroup.LayoutParams layoutParams = imageButton.getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.gravity = i3;
            }
            this.x.setOnClickListener(fVar);
        }
        if ((j3 & j7) != 0) {
            l.K(this.w, str2, BucketKey$BucketKeyValue.PASSIVE);
        }
        if ((j3 & 193) != 0) {
            this.x.setAspectRatio(f2);
        }
        if ((j3 & j4) != 0) {
            m.e(this.y, Boolean.valueOf(z3));
        }
        if ((j3 & 200) != 0) {
            in.swiggy.android.widgetlist.menufooter.di.a.D(this.y, gVar, hVar, str);
            u.v(this.z, str, 0, 0, drawable, str3, null, null, null, null, null, null);
        }
        if ((j3 & j6) != 0) {
            m.e(this.z, Boolean.valueOf(z));
        }
        if ((j3 & j5) != 0) {
            this.z.setIsInForeground(z2);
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
            this.B = 128L;
        }
        C();
    }
}
