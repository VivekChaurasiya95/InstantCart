package in.swiggy.android.instamartcommons.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager2.widget.ViewPager2;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.dls.im.componentkit.VideoFeedScrollIndicatorView;
import kotlin.ranges.r;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends z {
    public static final androidx.work.impl.model.z K;
    public static final SparseIntArray L;
    public final in.swiggy.android.commonapp_kit.databinding.b A;
    public final h B;
    public final DlsIcon C;
    public final FrameLayout D;
    public final FrameLayout E;
    public final View F;
    public final VideoFeedScrollIndicatorView G;
    public final ViewPager2 H;
    public in.swiggy.android.instamartcommons.imReels.fragment.k I;
    public long J;
    public final AppCompatImageView w;
    public final FrameLayout x;
    public final in.swiggy.android.commonapp_kit.databinding.d y;
    public final g z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(16);
        K = zVar;
        zVar.Q(0, new String[]{"layout_reels_shimmer", "layout_reels_error", "instamart_native_cart_crouton_layout", "layout_cart_error_message"}, new int[]{4, 5, 6, 7}, new int[]{in.swiggy.android.instamartcommons.e.layout_reels_shimmer, in.swiggy.android.instamartcommons.e.layout_reels_error, in.swiggy.android.commonapp_kit.d.instamart_native_cart_crouton_layout, in.swiggy.android.commonapp_kit.d.layout_cart_error_message});
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.video_feed_view_pager, 8);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.mute_icon, 9);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.appCompatImageView, 10);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.sneakPeekContainer, 11);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.sneakPeekOverlay, 12);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.sneakPeekLabelRow, 13);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.sneakPeekIcon, 14);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.sneakPeekText, 15);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(androidx.databinding.g gVar, View view) {
        super(13, view, gVar);
        Object[] objArrX = z.x(gVar, view, 16, K, L);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[10];
        FrameLayout frameLayout = (FrameLayout) objArrX[2];
        in.swiggy.android.commonapp_kit.databinding.d dVar = (in.swiggy.android.commonapp_kit.databinding.d) objArrX[7];
        g gVar2 = (g) objArrX[5];
        in.swiggy.android.commonapp_kit.databinding.b bVar = (in.swiggy.android.commonapp_kit.databinding.b) objArrX[6];
        h hVar = (h) objArrX[4];
        DlsIcon dlsIcon = (DlsIcon) objArrX[9];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[3];
        FrameLayout frameLayout3 = (FrameLayout) objArrX[11];
        View view2 = (View) objArrX[12];
        VideoFeedScrollIndicatorView videoFeedScrollIndicatorView = (VideoFeedScrollIndicatorView) objArrX[1];
        ViewPager2 viewPager2 = (ViewPager2) objArrX[8];
        this.w = appCompatImageView;
        this.x = frameLayout;
        this.y = dVar;
        this.z = gVar2;
        this.A = bVar;
        this.B = hVar;
        this.C = dlsIcon;
        this.D = frameLayout2;
        this.E = frameLayout3;
        this.F = view2;
        this.G = videoFeedScrollIndicatorView;
        this.H = viewPager2;
        this.J = -1L;
        frameLayout.setTag(null);
        if (dVar != null) {
            dVar.f10148k = this;
        }
        if (gVar2 != null) {
            gVar2.f10148k = this;
        }
        if (bVar != null) {
            bVar.f10148k = this;
        }
        if (hVar != null) {
            hVar.f10148k = this;
        }
        ((ConstraintLayout) objArrX[0]).setTag(null);
        frameLayout2.setTag(null);
        videoFeedScrollIndicatorView.setTag(null);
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
                    this.J |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 4096;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.B.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
        this.A.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.I = (in.swiggy.android.instamartcommons.imReels.fragment.k) obj;
        synchronized (this) {
            this.J |= 8192;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011d  */
    /* JADX WARN: Code duplicated, block: B:101:0x0120  */
    /* JADX WARN: Code duplicated, block: B:104:0x0129  */
    /* JADX WARN: Code duplicated, block: B:105:0x012c  */
    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x007a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0087  */
    /* JADX WARN: Code duplicated, block: B:47:0x008a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    /* JADX WARN: Code duplicated, block: B:53:0x009c  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00db  */
    /* JADX WARN: Code duplicated, block: B:78:0x00de  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00eb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0100  */
    /* JADX WARN: Code duplicated, block: B:91:0x0105  */
    /* JADX WARN: Code duplicated, block: B:94:0x010f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0112  */
    /* JADX WARN: Code duplicated, block: B:99:0x011b A[DONT_INVERT] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        int i4;
        int i5;
        boolean z3;
        String str;
        in.swiggy.android.imCart.crouton.f fVar;
        float f2;
        long j8;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean;
        ObservableFloat observableFloat;
        ObservableInt observableInt2;
        ObservableBoolean observableBoolean2;
        boolean z4;
        long j9;
        ObservableBoolean observableBoolean3;
        ObservableInt observableInt3;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        in.swiggy.android.instamartcommons.imReels.fragment.k kVar = this.I;
        if ((30631 & j2) != 0) {
            if ((j2 & 24577) == 0) {
                str = null;
            } else {
                ObservableField observableField = kVar != null ? kVar.u : null;
                R(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 24578) != 0) {
                j4 = 25600;
                ObservableBoolean observableBoolean4 = kVar != null ? kVar.D : null;
                R(1, observableBoolean4);
                if (observableBoolean4 != null) {
                    z = observableBoolean4.b;
                }
                if ((j2 & 24580) != 0) {
                    if (kVar != null) {
                        observableInt3 = kVar.F;
                    } else {
                        observableInt3 = null;
                    }
                    j5 = 25088;
                    R(2, observableInt3);
                    if (observableInt3 != null) {
                        i3 = observableInt3.b;
                    }
                    if ((j2 & 24608) == 0) {
                        z2 = false;
                    } else {
                        if (kVar != null) {
                            observableBoolean3 = kVar.C;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(5, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z2 = observableBoolean3.b;
                        } else {
                            z2 = false;
                        }
                    }
                    j8 = j2 & 24704;
                    j6 = 24576;
                    if (j8 != 0) {
                        if (kVar != null) {
                            observableBoolean2 = kVar.L;
                        } else {
                            observableBoolean2 = null;
                        }
                        j7 = 28928;
                        R(7, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z4 = observableBoolean2.b;
                        } else {
                            z4 = false;
                        }
                        if (j8 != 0) {
                            if (z4) {
                                j9 = 65536;
                            } else {
                                j9 = 32768;
                            }
                            j2 |= j9;
                        }
                        if (z4) {
                            i4 = 8;
                        }
                        if ((j2 & j7) != 0) {
                            if (kVar != null) {
                                observableFloat = kVar.K;
                                observableInt2 = kVar.I;
                            } else {
                                observableFloat = null;
                                observableInt2 = null;
                            }
                            R(8, observableFloat);
                            R(12, observableInt2);
                            if (observableFloat != null) {
                                f2 = observableFloat.b;
                            } else {
                                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if (observableInt2 != null) {
                                i5 = observableInt2.b;
                            } else {
                                i5 = 0;
                            }
                        } else {
                            i5 = 0;
                            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j2 & 24576) != 0 || kVar == null) {
                            fVar = null;
                        } else {
                            fVar = (in.swiggy.android.imCart.crouton.f) kVar.x.getF87262a();
                        }
                        if ((j2 & j5) != 0) {
                            if (kVar != null) {
                                observableBoolean = kVar.t;
                            } else {
                                observableBoolean = null;
                            }
                            j3 = 24704;
                            R(9, observableBoolean);
                            if (observableBoolean != null) {
                                z3 = observableBoolean.b;
                            }
                            if ((j2 & j4) == 0) {
                                i2 = 0;
                            } else {
                                if (kVar != null) {
                                    observableInt = kVar.E;
                                } else {
                                    observableInt = null;
                                }
                                R(10, observableInt);
                                if (observableInt != null) {
                                    i2 = observableInt.b;
                                } else {
                                    i2 = 0;
                                }
                            }
                        } else {
                            j3 = 24704;
                        }
                        z3 = false;
                        if ((j2 & j4) == 0) {
                            i2 = 0;
                        } else {
                            if (kVar != null) {
                                observableInt = kVar.E;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                            } else {
                                i2 = 0;
                            }
                        }
                    } else {
                        j7 = 28928;
                    }
                    i4 = 0;
                    if ((j2 & j7) != 0) {
                        if (kVar != null) {
                            observableFloat = kVar.K;
                            observableInt2 = kVar.I;
                        } else {
                            observableFloat = null;
                            observableInt2 = null;
                        }
                        R(8, observableFloat);
                        R(12, observableInt2);
                        if (observableFloat != null) {
                            f2 = observableFloat.b;
                        } else {
                            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (observableInt2 != null) {
                            i5 = observableInt2.b;
                        } else {
                            i5 = 0;
                        }
                    } else {
                        i5 = 0;
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j2 & 24576) != 0) {
                        fVar = null;
                    } else {
                        fVar = null;
                    }
                    if ((j2 & j5) != 0) {
                        if (kVar != null) {
                            observableBoolean = kVar.t;
                        } else {
                            observableBoolean = null;
                        }
                        j3 = 24704;
                        R(9, observableBoolean);
                        if (observableBoolean != null) {
                            z3 = observableBoolean.b;
                        }
                        if ((j2 & j4) == 0) {
                            i2 = 0;
                        } else {
                            if (kVar != null) {
                                observableInt = kVar.E;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                            } else {
                                i2 = 0;
                            }
                        }
                    } else {
                        j3 = 24704;
                    }
                    z3 = false;
                    if ((j2 & j4) == 0) {
                        i2 = 0;
                    } else {
                        if (kVar != null) {
                            observableInt = kVar.E;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                        } else {
                            i2 = 0;
                        }
                    }
                } else {
                    j5 = 25088;
                }
                i3 = 0;
                if ((j2 & 24608) == 0) {
                    z2 = false;
                } else {
                    if (kVar != null) {
                        observableBoolean3 = kVar.C;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(5, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z2 = observableBoolean3.b;
                    } else {
                        z2 = false;
                    }
                }
                j8 = j2 & 24704;
                j6 = 24576;
                if (j8 != 0) {
                    if (kVar != null) {
                        observableBoolean2 = kVar.L;
                    } else {
                        observableBoolean2 = null;
                    }
                    j7 = 28928;
                    R(7, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z4 = observableBoolean2.b;
                    } else {
                        z4 = false;
                    }
                    if (j8 != 0) {
                        if (z4) {
                            j9 = 65536;
                        } else {
                            j9 = 32768;
                        }
                        j2 |= j9;
                    }
                    if (z4) {
                        i4 = 8;
                    }
                    if ((j2 & j7) != 0) {
                        if (kVar != null) {
                            observableFloat = kVar.K;
                            observableInt2 = kVar.I;
                        } else {
                            observableFloat = null;
                            observableInt2 = null;
                        }
                        R(8, observableFloat);
                        R(12, observableInt2);
                        if (observableFloat != null) {
                            f2 = observableFloat.b;
                        } else {
                            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (observableInt2 != null) {
                            i5 = observableInt2.b;
                        } else {
                            i5 = 0;
                        }
                    } else {
                        i5 = 0;
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j2 & 24576) != 0) {
                        fVar = null;
                    } else {
                        fVar = null;
                    }
                    if ((j2 & j5) != 0) {
                        if (kVar != null) {
                            observableBoolean = kVar.t;
                        } else {
                            observableBoolean = null;
                        }
                        j3 = 24704;
                        R(9, observableBoolean);
                        if (observableBoolean != null) {
                            z3 = observableBoolean.b;
                        }
                        if ((j2 & j4) == 0) {
                            i2 = 0;
                        } else {
                            if (kVar != null) {
                                observableInt = kVar.E;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                            } else {
                                i2 = 0;
                            }
                        }
                    } else {
                        j3 = 24704;
                    }
                    z3 = false;
                    if ((j2 & j4) == 0) {
                        i2 = 0;
                    } else {
                        if (kVar != null) {
                            observableInt = kVar.E;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                        } else {
                            i2 = 0;
                        }
                    }
                } else {
                    j7 = 28928;
                }
                i4 = 0;
                if ((j2 & j7) != 0) {
                    if (kVar != null) {
                        observableFloat = kVar.K;
                        observableInt2 = kVar.I;
                    } else {
                        observableFloat = null;
                        observableInt2 = null;
                    }
                    R(8, observableFloat);
                    R(12, observableInt2);
                    if (observableFloat != null) {
                        f2 = observableFloat.b;
                    } else {
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if (observableInt2 != null) {
                        i5 = observableInt2.b;
                    } else {
                        i5 = 0;
                    }
                } else {
                    i5 = 0;
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j2 & 24576) != 0) {
                    fVar = null;
                } else {
                    fVar = null;
                }
                if ((j2 & j5) != 0) {
                    if (kVar != null) {
                        observableBoolean = kVar.t;
                    } else {
                        observableBoolean = null;
                    }
                    j3 = 24704;
                    R(9, observableBoolean);
                    if (observableBoolean != null) {
                        z3 = observableBoolean.b;
                    }
                    if ((j2 & j4) == 0) {
                        i2 = 0;
                    } else {
                        if (kVar != null) {
                            observableInt = kVar.E;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                        } else {
                            i2 = 0;
                        }
                    }
                } else {
                    j3 = 24704;
                }
                z3 = false;
                if ((j2 & j4) == 0) {
                    i2 = 0;
                } else {
                    if (kVar != null) {
                        observableInt = kVar.E;
                    } else {
                        observableInt = null;
                    }
                    R(10, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                    } else {
                        i2 = 0;
                    }
                }
            } else {
                j4 = 25600;
            }
            z = false;
            if ((j2 & 24580) != 0) {
                if (kVar != null) {
                    observableInt3 = kVar.F;
                } else {
                    observableInt3 = null;
                }
                j5 = 25088;
                R(2, observableInt3);
                if (observableInt3 != null) {
                    i3 = observableInt3.b;
                }
                if ((j2 & 24608) == 0) {
                    z2 = false;
                } else {
                    if (kVar != null) {
                        observableBoolean3 = kVar.C;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(5, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z2 = observableBoolean3.b;
                    } else {
                        z2 = false;
                    }
                }
                j8 = j2 & 24704;
                j6 = 24576;
                if (j8 != 0) {
                    if (kVar != null) {
                        observableBoolean2 = kVar.L;
                    } else {
                        observableBoolean2 = null;
                    }
                    j7 = 28928;
                    R(7, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z4 = observableBoolean2.b;
                    } else {
                        z4 = false;
                    }
                    if (j8 != 0) {
                        if (z4) {
                            j9 = 65536;
                        } else {
                            j9 = 32768;
                        }
                        j2 |= j9;
                    }
                    if (z4) {
                        i4 = 8;
                    }
                    if ((j2 & j7) != 0) {
                        if (kVar != null) {
                            observableFloat = kVar.K;
                            observableInt2 = kVar.I;
                        } else {
                            observableFloat = null;
                            observableInt2 = null;
                        }
                        R(8, observableFloat);
                        R(12, observableInt2);
                        if (observableFloat != null) {
                            f2 = observableFloat.b;
                        } else {
                            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (observableInt2 != null) {
                            i5 = observableInt2.b;
                        } else {
                            i5 = 0;
                        }
                    } else {
                        i5 = 0;
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j2 & 24576) != 0) {
                        fVar = null;
                    } else {
                        fVar = null;
                    }
                    if ((j2 & j5) != 0) {
                        if (kVar != null) {
                            observableBoolean = kVar.t;
                        } else {
                            observableBoolean = null;
                        }
                        j3 = 24704;
                        R(9, observableBoolean);
                        if (observableBoolean != null) {
                            z3 = observableBoolean.b;
                        }
                        if ((j2 & j4) == 0) {
                            i2 = 0;
                        } else {
                            if (kVar != null) {
                                observableInt = kVar.E;
                            } else {
                                observableInt = null;
                            }
                            R(10, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                            } else {
                                i2 = 0;
                            }
                        }
                    } else {
                        j3 = 24704;
                    }
                    z3 = false;
                    if ((j2 & j4) == 0) {
                        i2 = 0;
                    } else {
                        if (kVar != null) {
                            observableInt = kVar.E;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                        } else {
                            i2 = 0;
                        }
                    }
                } else {
                    j7 = 28928;
                }
                i4 = 0;
                if ((j2 & j7) != 0) {
                    if (kVar != null) {
                        observableFloat = kVar.K;
                        observableInt2 = kVar.I;
                    } else {
                        observableFloat = null;
                        observableInt2 = null;
                    }
                    R(8, observableFloat);
                    R(12, observableInt2);
                    if (observableFloat != null) {
                        f2 = observableFloat.b;
                    } else {
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if (observableInt2 != null) {
                        i5 = observableInt2.b;
                    } else {
                        i5 = 0;
                    }
                } else {
                    i5 = 0;
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j2 & 24576) != 0) {
                    fVar = null;
                } else {
                    fVar = null;
                }
                if ((j2 & j5) != 0) {
                    if (kVar != null) {
                        observableBoolean = kVar.t;
                    } else {
                        observableBoolean = null;
                    }
                    j3 = 24704;
                    R(9, observableBoolean);
                    if (observableBoolean != null) {
                        z3 = observableBoolean.b;
                    }
                    if ((j2 & j4) == 0) {
                        i2 = 0;
                    } else {
                        if (kVar != null) {
                            observableInt = kVar.E;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                        } else {
                            i2 = 0;
                        }
                    }
                } else {
                    j3 = 24704;
                }
                z3 = false;
                if ((j2 & j4) == 0) {
                    i2 = 0;
                } else {
                    if (kVar != null) {
                        observableInt = kVar.E;
                    } else {
                        observableInt = null;
                    }
                    R(10, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                    } else {
                        i2 = 0;
                    }
                }
            } else {
                j5 = 25088;
            }
            i3 = 0;
            if ((j2 & 24608) == 0) {
                z2 = false;
            } else {
                if (kVar != null) {
                    observableBoolean3 = kVar.C;
                } else {
                    observableBoolean3 = null;
                }
                R(5, observableBoolean3);
                if (observableBoolean3 != null) {
                    z2 = observableBoolean3.b;
                } else {
                    z2 = false;
                }
            }
            j8 = j2 & 24704;
            j6 = 24576;
            if (j8 != 0) {
                if (kVar != null) {
                    observableBoolean2 = kVar.L;
                } else {
                    observableBoolean2 = null;
                }
                j7 = 28928;
                R(7, observableBoolean2);
                if (observableBoolean2 != null) {
                    z4 = observableBoolean2.b;
                } else {
                    z4 = false;
                }
                if (j8 != 0) {
                    if (z4) {
                        j9 = 65536;
                    } else {
                        j9 = 32768;
                    }
                    j2 |= j9;
                }
                if (z4) {
                    i4 = 8;
                }
                if ((j2 & j7) != 0) {
                    if (kVar != null) {
                        observableFloat = kVar.K;
                        observableInt2 = kVar.I;
                    } else {
                        observableFloat = null;
                        observableInt2 = null;
                    }
                    R(8, observableFloat);
                    R(12, observableInt2);
                    if (observableFloat != null) {
                        f2 = observableFloat.b;
                    } else {
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if (observableInt2 != null) {
                        i5 = observableInt2.b;
                    } else {
                        i5 = 0;
                    }
                } else {
                    i5 = 0;
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j2 & 24576) != 0) {
                    fVar = null;
                } else {
                    fVar = null;
                }
                if ((j2 & j5) != 0) {
                    if (kVar != null) {
                        observableBoolean = kVar.t;
                    } else {
                        observableBoolean = null;
                    }
                    j3 = 24704;
                    R(9, observableBoolean);
                    if (observableBoolean != null) {
                        z3 = observableBoolean.b;
                    }
                    if ((j2 & j4) == 0) {
                        i2 = 0;
                    } else {
                        if (kVar != null) {
                            observableInt = kVar.E;
                        } else {
                            observableInt = null;
                        }
                        R(10, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                        } else {
                            i2 = 0;
                        }
                    }
                } else {
                    j3 = 24704;
                }
                z3 = false;
                if ((j2 & j4) == 0) {
                    i2 = 0;
                } else {
                    if (kVar != null) {
                        observableInt = kVar.E;
                    } else {
                        observableInt = null;
                    }
                    R(10, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                    } else {
                        i2 = 0;
                    }
                }
            } else {
                j7 = 28928;
            }
            i4 = 0;
            if ((j2 & j7) != 0) {
                if (kVar != null) {
                    observableFloat = kVar.K;
                    observableInt2 = kVar.I;
                } else {
                    observableFloat = null;
                    observableInt2 = null;
                }
                R(8, observableFloat);
                R(12, observableInt2);
                if (observableFloat != null) {
                    f2 = observableFloat.b;
                } else {
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if (observableInt2 != null) {
                    i5 = observableInt2.b;
                } else {
                    i5 = 0;
                }
            } else {
                i5 = 0;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j2 & 24576) != 0) {
                fVar = null;
            } else {
                fVar = null;
            }
            if ((j2 & j5) != 0) {
                if (kVar != null) {
                    observableBoolean = kVar.t;
                } else {
                    observableBoolean = null;
                }
                j3 = 24704;
                R(9, observableBoolean);
                if (observableBoolean != null) {
                    z3 = observableBoolean.b;
                }
                if ((j2 & j4) == 0) {
                    i2 = 0;
                } else {
                    if (kVar != null) {
                        observableInt = kVar.E;
                    } else {
                        observableInt = null;
                    }
                    R(10, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                    } else {
                        i2 = 0;
                    }
                }
            } else {
                j3 = 24704;
            }
            z3 = false;
            if ((j2 & j4) == 0) {
                i2 = 0;
            } else {
                if (kVar != null) {
                    observableInt = kVar.E;
                } else {
                    observableInt = null;
                }
                R(10, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
        } else {
            j3 = 24704;
            j4 = 25600;
            j5 = 25088;
            j6 = 24576;
            j7 = 28928;
            i2 = 0;
            z = false;
            i3 = 0;
            z2 = false;
            i4 = 0;
            i5 = 0;
            z3 = false;
            str = null;
            fVar = null;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        if ((j2 & j4) != 0) {
            float f3 = i2;
            kotlin.jvm.internal.m.j0(this.x, f3);
            kotlin.jvm.internal.m.j0(this.D, f3);
        }
        if ((j2 & 24580) != 0) {
            float f4 = i3;
            kotlin.jvm.internal.m.e0(this.y.f10142e, f4);
            kotlin.jvm.internal.m.e0(this.A.f10142e, f4);
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.z0(this.y.f10142e, z3);
        }
        if ((j2 & 24577) != 0) {
            this.y.Z(str);
        }
        if ((j2 & 24578) != 0) {
            com.facebook.appevents.c.z0(this.z.f10142e, z);
        }
        if ((j2 & j6) != 0) {
            this.z.Z(kVar);
            this.A.Z(fVar);
            this.B.Z(kVar);
        }
        if ((16384 & j2) != 0) {
            this.A.a0(Boolean.TRUE);
        }
        if ((j2 & 24608) != 0) {
            com.facebook.appevents.c.z0(this.B.f10142e, z2);
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.d(this.G, i4);
        }
        if ((j2 & j7) != 0) {
            VideoFeedScrollIndicatorView videoFeedScrollIndicatorView = this.G;
            videoFeedScrollIndicatorView.getClass();
            int iMax = Math.max(i5, 0);
            float fC = r.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Math.max(iMax - 1, 0));
            if (videoFeedScrollIndicatorView.f83418a != iMax || Math.abs(videoFeedScrollIndicatorView.b - fC) >= 1.0E-5f) {
                videoFeedScrollIndicatorView.f83418a = iMax;
                videoFeedScrollIndicatorView.b = fC;
                videoFeedScrollIndicatorView.invalidate();
            }
        }
        this.B.h();
        this.z.h();
        this.A.h();
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.J != 0) {
                    return true;
                }
                return this.B.p() || this.z.p() || this.A.p() || this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.J = 16384L;
        }
        this.B.t();
        this.z.t();
        this.A.t();
        this.y.t();
        C();
    }
}
