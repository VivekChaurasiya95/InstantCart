package in.swiggy.android.dash.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.viewpager.widget.ViewPager;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commonsui.view.IconTextView;
import in.swiggy.android.commonsui.viewpager.indicatordots.WormDotsIndicator;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends androidx.databinding.z {
    public static final SparseIntArray F;
    public final ViewPager A;
    public final WormDotsIndicator B;
    public in.swiggy.android.dash.alternativeselection.f C;
    public final IconTextView D;
    public long E;
    public final IconTextView w;
    public final LinearLayout x;
    public final ImageView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.circleGreen, 8);
        sparseIntArray.put(in.swiggy.android.dash.h.tickGreen, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 10, null, F);
        IconTextView iconTextView = (IconTextView) objArrX[7];
        LinearLayout linearLayout = (LinearLayout) objArrX[4];
        ImageView imageView = (ImageView) objArrX[6];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        ViewPager viewPager = (ViewPager) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        WormDotsIndicator wormDotsIndicator = (WormDotsIndicator) objArrX[3];
        this.w = iconTextView;
        this.x = linearLayout;
        this.y = imageView;
        this.z = dlsTextView;
        this.A = viewPager;
        this.B = wormDotsIndicator;
        this.E = -1L;
        iconTextView.setTag(null);
        linearLayout.setTag(null);
        imageView.setTag(null);
        dlsTextView.setTag(null);
        IconTextView iconTextView2 = (IconTextView) objArrX[5];
        this.D = iconTextView2;
        iconTextView2.setTag(null);
        viewPager.setTag(null);
        constraintLayout.setTag(null);
        wormDotsIndicator.setTag(null);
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
        this.C = (in.swiggy.android.dash.alternativeselection.f) obj;
        synchronized (this) {
            this.E |= 64;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004a  */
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
    /* JADX WARN: Code duplicated, block: B:68:0x00c6  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        ObservableArrayList observableArrayList;
        String str;
        in.swiggy.android.commonsui.viewpager.indicatordots.b bVar;
        in.swiggy.android.dash.alternativeselection.a aVar;
        in.swiggy.android.dash.alternativeselection.a aVar2;
        int i2;
        String str2;
        int i3;
        int i4;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.dash.alternativeselection.f fVar = this.C;
        if ((255 & j2) != 0) {
            if ((j2 & 192) == 0 || fVar == null) {
                j4 = 224;
                bVar = null;
                aVar = null;
                aVar2 = null;
            } else {
                aVar = fVar.H;
                bVar = fVar.M;
                j4 = 224;
                aVar2 = fVar.G;
            }
            if ((j2 & 193) == 0) {
                i2 = 0;
            } else {
                ObservableInt observableInt3 = fVar != null ? fVar.f40754m : null;
                R(0, observableInt3);
                if (observableInt3 != null) {
                    i2 = observableInt3.b;
                } else {
                    i2 = 0;
                }
            }
            if ((j2 & 194) != 0) {
                ObservableField observableField2 = fVar != null ? fVar.s : null;
                j5 = 208;
                R(1, observableField2);
                str = observableField2 != null ? (String) observableField2.e() : null;
                if ((j2 & 196) == 0) {
                    str2 = null;
                } else {
                    if (fVar != null) {
                        observableField = fVar.p;
                    } else {
                        observableField = null;
                    }
                    R(2, observableField);
                    if (observableField != null) {
                        str2 = (String) observableField.e();
                    } else {
                        str2 = null;
                    }
                }
                if ((j2 & 200) != 0) {
                    if (fVar != null) {
                        observableInt2 = fVar.n;
                    } else {
                        observableInt2 = null;
                    }
                    j3 = 200;
                    R(3, observableInt2);
                    i3 = observableInt2 != null ? observableInt2.b : 0;
                    if ((j2 & j5) == 0) {
                        i4 = 0;
                    } else {
                        if (fVar != null) {
                            observableInt = fVar.o;
                        } else {
                            observableInt = null;
                        }
                        R(4, observableInt);
                        if (observableInt != null) {
                            i4 = observableInt.b;
                        } else {
                            i4 = 0;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (fVar != null) {
                            observableArrayList = fVar.f40753l;
                        } else {
                            observableArrayList = null;
                        }
                        T(5, observableArrayList);
                    } else {
                        observableArrayList = null;
                    }
                } else {
                    j3 = 200;
                }
                if ((j2 & j5) == 0) {
                    i4 = 0;
                } else {
                    if (fVar != null) {
                        observableInt = fVar.o;
                    } else {
                        observableInt = null;
                    }
                    R(4, observableInt);
                    if (observableInt != null) {
                        i4 = observableInt.b;
                    } else {
                        i4 = 0;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (fVar != null) {
                        observableArrayList = fVar.f40753l;
                    } else {
                        observableArrayList = null;
                    }
                    T(5, observableArrayList);
                } else {
                    observableArrayList = null;
                }
            } else {
                j5 = 208;
            }
            if ((j2 & 196) == 0) {
                str2 = null;
            } else {
                if (fVar != null) {
                    observableField = fVar.p;
                } else {
                    observableField = null;
                }
                R(2, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 200) != 0) {
                if (fVar != null) {
                    observableInt2 = fVar.n;
                } else {
                    observableInt2 = null;
                }
                j3 = 200;
                R(3, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j2 & j5) == 0) {
                    i4 = 0;
                } else {
                    if (fVar != null) {
                        observableInt = fVar.o;
                    } else {
                        observableInt = null;
                    }
                    R(4, observableInt);
                    if (observableInt != null) {
                        i4 = observableInt.b;
                    } else {
                        i4 = 0;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (fVar != null) {
                        observableArrayList = fVar.f40753l;
                    } else {
                        observableArrayList = null;
                    }
                    T(5, observableArrayList);
                } else {
                    observableArrayList = null;
                }
            } else {
                j3 = 200;
            }
            if ((j2 & j5) == 0) {
                i4 = 0;
            } else {
                if (fVar != null) {
                    observableInt = fVar.o;
                } else {
                    observableInt = null;
                }
                R(4, observableInt);
                if (observableInt != null) {
                    i4 = observableInt.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & j4) != 0) {
                if (fVar != null) {
                    observableArrayList = fVar.f40753l;
                } else {
                    observableArrayList = null;
                }
                T(5, observableArrayList);
            } else {
                observableArrayList = null;
            }
        } else {
            j3 = 200;
            j4 = 224;
            j5 = 208;
            observableArrayList = null;
            str = null;
            bVar = null;
            aVar = null;
            aVar2 = null;
            i2 = 0;
            str2 = null;
            i3 = 0;
            i4 = 0;
        }
        long j6 = j2 & j4;
        HashMap map = j6 != 0 ? (HashMap) in.swiggy.android.dash.binding.c.f40773i.getF87262a() : null;
        long j7 = j2 & 128;
        int i5 = j7 != 0 ? in.swiggy.android.dash.h.pager : 0;
        if ((j2 & 192) != 0) {
            com.facebook.appevents.c.o0(this.w, aVar2);
            com.facebook.appevents.c.o0(this.x, aVar);
            com.facebook.appevents.c.o0(this.D, aVar2);
            this.A.b(bVar);
        }
        if ((j2 & 194) != 0) {
            com.google.android.play.core.splitinstall.l.K(this.y, str, BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        if ((j2 & 196) != 0) {
            com.bumptech.glide.d.y0(this.z, str2);
        }
        if ((j2 & j5) != 0) {
            androidx.camera.core.impl.utils.executor.i.Z(this.A, i4);
        }
        if ((j2 & j3) != 0) {
            androidx.camera.core.impl.utils.executor.i.e0(this.A, i3);
        }
        if ((j2 & 193) != 0) {
            this.A.setPageMargin(i2);
        }
        if (j6 != 0) {
            androidx.camera.core.impl.utils.executor.i.V(this.A, map, observableArrayList);
        }
        if (j7 != 0) {
            WormDotsIndicator wormDotsIndicator = this.B;
            wormDotsIndicator.getClass();
            wormDotsIndicator.setViewPager((ViewPager) wormDotsIndicator.getRootView().findViewById(i5));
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
