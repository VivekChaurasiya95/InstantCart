package in.swiggy.android.widgetitem.dishfirst.databinding;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.facebook.appevents.c;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.commonsui.view.decorations.HorizontalListMarginDecoration$MarginStrategy;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoModel;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoView;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dodigitalmenu.model.n;
import in.swiggy.android.dodigitalmenu.view.ParentCategoryView;
import in.swiggy.android.dodigitalmenu.viewmodel.f;
import in.swiggy.android.dodigitalmenu.viewmodel.h;
import in.swiggy.android.dodigitalmenu.viewmodel.m0;
import in.swiggy.android.mxn_common.bindingadapters.e;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CategoryItemBorderStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.TextStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.dinersone.feature.dineout.parentcategory.model.CategoryInfo;
import in.swiggy.android.tejas.dinersone.feature.dineout.parentcategory.model.ParentCategoryItem;
import in.swiggy.android.tejas.dinersone.feature.dineout.parentcategory.model.ParentCategoryWithTransitionEntity;
import in.swiggy.android.widget.multisizemxn.d;
import in.swiggy.android.widget.primaryfilters.b;
import in.swiggy.android.widgetitem.dishfirst.item.RecommendedDishFirstImmersiveItem;
import in.swiggy.android.widgetitem.dishfirst.l;
import in.swiggy.android.widgetitem.dishfirst.q;
import in.swiggy.android.widgetitem.dishfirst.t;
import in.swiggy.android.widgetitem.dishfirst.u;
import in.swiggy.dls.componentkit.menuitem.RecommendedDishFirstRevampedItemToing;
import in.swiggy.dls.componentkit.menuitem.RecommendedDishFirstRevampedItemToingBoldV2;
import in.swiggy.dls.componentkit.menuitem.RecommendedDishFirstRevampedItemToingV2;
import in.swiggy.dls.componentkit.menuitem.c0;
import in.swiggy.dls.componentkit.menuitem.y;
import in.swiggy.dls.do_component_kit.digitalmenuActionWidget.ui.DigitalMenuSwitchNextCategoryWidget;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends z {
    public final /* synthetic */ int w;
    public long x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view, int i2) {
        super(2, view, gVar);
        this.w = i2;
        switch (i2) {
            case 1:
                RecommendedDishFirstRevampedItemToing recommendedDishFirstRevampedItemToing = (RecommendedDishFirstRevampedItemToing) z.x(gVar, view, 1, null, null)[0];
                super(3, view, gVar);
                this.y = recommendedDishFirstRevampedItemToing;
                this.x = -1L;
                recommendedDishFirstRevampedItemToing.setTag((Object) null);
                K(view);
                t();
                break;
            case 2:
                RecommendedDishFirstRevampedItemToingBoldV2 recommendedDishFirstRevampedItemToingBoldV2 = (RecommendedDishFirstRevampedItemToingBoldV2) z.x(gVar, view, 1, null, null)[0];
                super(4, view, gVar);
                this.y = recommendedDishFirstRevampedItemToingBoldV2;
                this.x = -1L;
                recommendedDishFirstRevampedItemToingBoldV2.setTag((Object) null);
                K(view);
                t();
                break;
            case 3:
                RecommendedDishFirstRevampedItemToingV2 recommendedDishFirstRevampedItemToingV2 = (RecommendedDishFirstRevampedItemToingV2) z.x(gVar, view, 1, null, null)[0];
                super(4, view, gVar);
                this.y = recommendedDishFirstRevampedItemToingV2;
                this.x = -1L;
                recommendedDishFirstRevampedItemToingV2.setTag((Object) null);
                K(view);
                t();
                break;
            case 4:
                ImageView imageView = (ImageView) z.x(gVar, view, 1, null, null)[0];
                super(2, view, gVar);
                this.y = imageView;
                this.x = -1L;
                imageView.setTag(null);
                K(view);
                t();
                break;
            case 5:
                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) z.x(gVar, view, 1, null, null)[0];
                super(3, view, gVar);
                this.y = dLSLottieAnimationView;
                this.x = -1L;
                dLSLottieAnimationView.setTag(null);
                K(view);
                t();
                break;
            case 6:
                ExoPlayerCustomVideoView exoPlayerCustomVideoView = (ExoPlayerCustomVideoView) z.x(gVar, view, 1, null, null)[0];
                super(4, view, gVar);
                this.y = exoPlayerCustomVideoView;
                this.x = -1L;
                exoPlayerCustomVideoView.setTag(null);
                K(view);
                t();
                break;
            case 7:
                RecyclerView recyclerView = (RecyclerView) z.x(gVar, view, 1, null, null)[0];
                super(5, view, gVar);
                this.y = recyclerView;
                this.x = -1L;
                recyclerView.setTag(null);
                K(view);
                t();
                break;
            case 8:
                DigitalMenuSwitchNextCategoryWidget digitalMenuSwitchNextCategoryWidget = (DigitalMenuSwitchNextCategoryWidget) z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = digitalMenuSwitchNextCategoryWidget;
                this.x = -1L;
                digitalMenuSwitchNextCategoryWidget.setTag(null);
                K(view);
                t();
                break;
            case 9:
                Object[] objArrX = z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                ParentCategoryView parentCategoryView = (ParentCategoryView) objArrX[0];
                this.z = parentCategoryView;
                parentCategoryView.setTag(null);
                K(view);
                t();
                break;
            case 10:
                Object[] objArrX2 = z.x(gVar, view, 2, null, null);
                DlsTextView dlsTextView = (DlsTextView) objArrX2[1];
                super(1, view, gVar);
                this.y = dlsTextView;
                this.x = -1L;
                ((ConstraintLayout) objArrX2[0]).setTag(null);
                dlsTextView.setTag(null);
                K(view);
                t();
                break;
            default:
                RecommendedDishFirstImmersiveItem recommendedDishFirstImmersiveItem = (RecommendedDishFirstImmersiveItem) z.x(gVar, view, 1, null, null)[0];
                this.y = recommendedDishFirstImmersiveItem;
                this.x = -1L;
                recommendedDishFirstImmersiveItem.setTag((Object) null);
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
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 1:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 2:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 8;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 3:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 8;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 4:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 5:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 6:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 8;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 7:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 8;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 4) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 16;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 8:
                return false;
            case 9:
                return false;
            default:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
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
                this.z = (l) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 1:
                if (225 != i2) {
                    return false;
                }
                this.z = (q) obj;
                synchronized (this) {
                    this.x |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 2:
                if (225 != i2) {
                    return false;
                }
                this.z = (t) obj;
                synchronized (this) {
                    this.x |= 16;
                    break;
                }
                c(225);
                C();
                return true;
            case 3:
                if (225 != i2) {
                    return false;
                }
                this.z = (u) obj;
                synchronized (this) {
                    this.x |= 16;
                    break;
                }
                c(225);
                C();
                return true;
            case 4:
                if (225 != i2) {
                    return false;
                }
                this.z = (d) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 5:
                if (225 != i2) {
                    return false;
                }
                this.z = (d) obj;
                synchronized (this) {
                    this.x |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 6:
                if (225 != i2) {
                    return false;
                }
                this.z = (d) obj;
                synchronized (this) {
                    this.x |= 16;
                    break;
                }
                c(225);
                C();
                return true;
            case 7:
                if (225 != i2) {
                    return false;
                }
                this.z = (b) obj;
                synchronized (this) {
                    this.x |= 32;
                    break;
                }
                c(225);
                C();
                return true;
            case 8:
                if (225 != i2) {
                    return false;
                }
                this.z = (h) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 9:
                if (225 != i2) {
                    return false;
                }
                this.y = (m0) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            default:
                if (225 != i2) {
                    return false;
                }
                this.z = (f) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x0384 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x004f  */
    /* JADX WARN: Code duplicated, block: B:160:0x0386  */
    /* JADX WARN: Code duplicated, block: B:162:0x038a  */
    /* JADX WARN: Code duplicated, block: B:165:0x0391  */
    /* JADX WARN: Code duplicated, block: B:166:0x0394  */
    /* JADX WARN: Code duplicated, block: B:169:0x039b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x039d  */
    /* JADX WARN: Code duplicated, block: B:171:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:174:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:176:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:178:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:183:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:186:0x03e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:187:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:188:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:191:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:197:0x0423  */
    /* JADX WARN: Code duplicated, block: B:200:0x0430  */
    /* JADX WARN: Code duplicated, block: B:203:0x046d  */
    /* JADX WARN: Code duplicated, block: B:205:0x0476 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:208:0x0487  */
    /* JADX WARN: Code duplicated, block: B:211:0x0490  */
    /* JADX WARN: Code duplicated, block: B:214:0x049d  */
    /* JADX WARN: Code duplicated, block: B:216:0x04a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:253:0x0535  */
    /* JADX WARN: Code duplicated, block: B:334:0x0632  */
    /* JADX WARN: Code duplicated, block: B:348:0x0664 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:349:0x0666  */
    /* JADX WARN: Code duplicated, block: B:350:0x0669  */
    /* JADX WARN: Code duplicated, block: B:353:0x066f  */
    /* JADX WARN: Code duplicated, block: B:354:0x0672  */
    /* JADX WARN: Code duplicated, block: B:356:0x0675 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:357:0x0677  */
    /* JADX WARN: Code duplicated, block: B:358:0x067a  */
    /* JADX WARN: Code duplicated, block: B:360:0x067e  */
    /* JADX WARN: Code duplicated, block: B:362:0x0686  */
    /* JADX WARN: Code duplicated, block: B:395:0x070d  */
    /* JADX WARN: Code duplicated, block: B:444:0x0793  */
    /* JADX WARN: Code duplicated, block: B:454:0x07ac  */
    /* JADX WARN: Code duplicated, block: B:463:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:472:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:512:0x086b  */
    /* JADX WARN: Code duplicated, block: B:522:0x0884  */
    /* JADX WARN: Code duplicated, block: B:531:0x08a1  */
    /* JADX WARN: Code duplicated, block: B:540:0x08bc  */
    /* JADX WARN: Code duplicated, block: B:580:0x0945  */
    /* JADX WARN: Code duplicated, block: B:590:0x0964  */
    /* JADX WARN: Code duplicated, block: B:600:0x0982  */
    /* JADX WARN: Code duplicated, block: B:636:0x09f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:637:0x09f7  */
    /* JADX WARN: Code duplicated, block: B:639:0x09fd  */
    /* JADX WARN: Code duplicated, block: B:642:0x0a04  */
    /* JADX WARN: Code duplicated, block: B:647:0x0a19  */
    /* JADX WARN: Code duplicated, block: B:650:0x0a26  */
    /* JADX WARN: Code duplicated, block: B:689:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:690:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:703:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0241  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() throws Throwable {
        long j2;
        int i2;
        c0 c0Var;
        int i3;
        ObservableField observableFieldY0;
        long j3;
        int i4;
        y yVar;
        int i5;
        c0 c0Var2;
        long j4;
        y yVar2;
        int iB;
        c0 c0Var3;
        boolean z;
        int i6;
        long j5;
        y yVar3;
        int iB2;
        c0 c0Var4;
        boolean z2;
        int i7;
        long j6;
        int i8;
        String str;
        String str2;
        long j7;
        int i9;
        boolean z3;
        String str3;
        in.swiggy.android.commonsui.utils.f fVar;
        boolean z4;
        in.swiggy.android.commonsui.utils.f fVar2;
        String str4;
        long j8;
        ObservableBoolean observableBoolean;
        boolean z5;
        ObservableField observableField;
        long j9;
        int i10;
        LifeCycleVideoViewConstants lifeCycleVideoViewConstants;
        boolean zG;
        boolean z6;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel;
        boolean zG2;
        long j10;
        long j11;
        long j12;
        int i11;
        int i12;
        boolean z7;
        in.swiggy.android.listingkit.f fVar3;
        int i13;
        in.swiggy.android.feature.listing.decorations.a aVar;
        in.swiggy.android.widget.clustercard.h hVar;
        List list;
        HashMap map;
        ThemeCategories themeCategories;
        boolean z8;
        final d1 layoutManager;
        RecyclerView recyclerView;
        List list2;
        e eVar;
        int i14;
        ThemeCategories themeCategories2;
        in.swiggy.android.listingkit.f fVar4;
        HashMap map2;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        boolean z9;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        long j13;
        long j14;
        Throwable th;
        List list3;
        List<ParentCategoryItem> info;
        DisplayMetrics displayMetrics;
        Pair pair;
        in.swiggy.android.dodigitalmenu.model.a aVar2;
        in.swiggy.android.dls.imageloading.e eVar2;
        AnalyticsData analyticsData;
        AnalyticsData analyticsData2;
        TextStyle textStyle;
        LabelFont fontName;
        long j15;
        String str5;
        int i15 = 1;
        switch (this.w) {
            case 0:
                synchronized (this) {
                    j2 = this.x;
                    this.x = 0L;
                    break;
                }
                l lVar = (l) this.z;
                if ((15 & j2) != 0) {
                    if ((j2 & 13) != 0) {
                        ObservableInt observableInt4 = lVar != null ? lVar.W1 : null;
                        i3 = 0;
                        R(0, observableInt4);
                        if (observableInt4 != null) {
                            i2 = observableInt4.b;
                        }
                        if ((j2 & 14) == 0) {
                            if (lVar != null) {
                                observableFieldY0 = lVar.Y0();
                            } else {
                                observableFieldY0 = null;
                            }
                            R(1, observableFieldY0);
                            c0Var = observableFieldY0 != null ? (c0) observableFieldY0.e() : null;
                        }
                        if ((j2 & 14) != 0) {
                            ((RecommendedDishFirstImmersiveItem) this.y).setDataModel(c0Var);
                        }
                        if ((j2 & 13) != 0) {
                            ((RecommendedDishFirstImmersiveItem) this.y).setQuantity(i2);
                            return;
                        }
                        return;
                    }
                    i3 = 0;
                    i2 = i3;
                    if ((j2 & 14) == 0) {
                        if (lVar != null) {
                            observableFieldY0 = lVar.Y0();
                        } else {
                            observableFieldY0 = null;
                        }
                        R(1, observableFieldY0);
                        if (observableFieldY0 != null) {
                        }
                    }
                    if ((j2 & 14) != 0) {
                        ((RecommendedDishFirstImmersiveItem) this.y).setDataModel(c0Var);
                    }
                    if ((j2 & 13) != 0) {
                        ((RecommendedDishFirstImmersiveItem) this.y).setQuantity(i2);
                        return;
                    }
                    return;
                }
                i2 = 0;
                if ((j2 & 14) != 0) {
                    ((RecommendedDishFirstImmersiveItem) this.y).setDataModel(c0Var);
                }
                if ((j2 & 13) != 0) {
                    ((RecommendedDishFirstImmersiveItem) this.y).setQuantity(i2);
                    return;
                }
                return;
            case 1:
                synchronized (this) {
                    j3 = this.x;
                    this.x = 0L;
                    break;
                }
                q qVar = (q) this.z;
                if ((j3 & 31) != 0) {
                    int iB3 = ((j3 & 24) == 0 || qVar == null) ? 0 : qVar.b();
                    if ((j3 & 25) == 0) {
                        i4 = 0;
                    } else {
                        ObservableInt observableInt5 = qVar != null ? qVar.W1 : null;
                        R(0, observableInt5);
                        if (observableInt5 != null) {
                            i4 = observableInt5.b;
                        } else {
                            i4 = 0;
                        }
                    }
                    if ((j3 & 26) == 0) {
                        c0Var2 = null;
                    } else {
                        ObservableField observableFieldY1 = qVar != null ? qVar.Y0() : null;
                        R(1, observableFieldY1);
                        if (observableFieldY1 != null) {
                            c0Var2 = (c0) observableFieldY1.e();
                        } else {
                            c0Var2 = null;
                        }
                    }
                    if ((j3 & 28) == 0) {
                        yVar = null;
                    } else {
                        ObservableField observableField2 = qVar != null ? qVar.c2 : null;
                        R(2, observableField2);
                        if (observableField2 != null) {
                            yVar = (y) observableField2.e();
                        } else {
                            yVar = null;
                        }
                    }
                    i5 = iB3;
                } else {
                    i4 = 0;
                    yVar = null;
                    i5 = 0;
                    c0Var2 = null;
                }
                if ((j3 & 26) != 0) {
                    ((RecommendedDishFirstRevampedItemToing) this.y).setDataModel(c0Var2);
                }
                if ((j3 & 24) != 0) {
                    c.k0((RecommendedDishFirstRevampedItemToing) this.y, i5);
                }
                if ((j3 & 25) != 0) {
                    ((RecommendedDishFirstRevampedItemToing) this.y).setQuantity(i4);
                }
                if ((j3 & 28) != 0) {
                    ((RecommendedDishFirstRevampedItemToing) this.y).o(yVar);
                    return;
                }
                return;
            case 2:
                synchronized (this) {
                    j4 = this.x;
                    this.x = 0L;
                    break;
                }
                t tVar = (t) this.z;
                if ((j4 & 63) != 0) {
                    iB = ((j4 & 48) == 0 || tVar == null) ? 0 : tVar.b();
                    if ((j4 & 49) == 0) {
                        z = false;
                    } else {
                        ObservableBoolean observableBoolean4 = tVar != null ? tVar.d2 : null;
                        R(0, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z = observableBoolean4.b;
                        } else {
                            z = false;
                        }
                    }
                    if ((j4 & 50) == 0) {
                        i6 = 0;
                    } else {
                        ObservableInt observableInt6 = tVar != null ? tVar.W1 : null;
                        R(1, observableInt6);
                        if (observableInt6 != null) {
                            i6 = observableInt6.b;
                        } else {
                            i6 = 0;
                        }
                    }
                    if ((j4 & 52) == 0) {
                        c0Var3 = null;
                    } else {
                        ObservableField observableFieldY2 = tVar != null ? tVar.Y0() : null;
                        R(2, observableFieldY2);
                        if (observableFieldY2 != null) {
                            c0Var3 = (c0) observableFieldY2.e();
                        } else {
                            c0Var3 = null;
                        }
                    }
                    if ((j4 & 56) == 0) {
                        yVar2 = null;
                    } else {
                        ObservableField observableField3 = tVar != null ? tVar.e2 : null;
                        R(3, observableField3);
                        if (observableField3 != null) {
                            yVar2 = (y) observableField3.e();
                        } else {
                            yVar2 = null;
                        }
                    }
                } else {
                    yVar2 = null;
                    iB = 0;
                    c0Var3 = null;
                    z = false;
                    i6 = 0;
                }
                if ((j4 & 52) != 0) {
                    ((RecommendedDishFirstRevampedItemToingBoldV2) this.y).setDataModel(c0Var3);
                }
                if ((j4 & 48) != 0) {
                    c.k0((RecommendedDishFirstRevampedItemToingBoldV2) this.y, iB);
                }
                if ((j4 & 49) != 0) {
                    RecommendedDishFirstRevampedItemToingBoldV2 recommendedDishFirstRevampedItemToingBoldV2 = (RecommendedDishFirstRevampedItemToingBoldV2) this.y;
                    recommendedDishFirstRevampedItemToingBoldV2.getClass();
                    recommendedDishFirstRevampedItemToingBoldV2.setPlayPriceComparisonStrip(z);
                }
                if ((j4 & 50) != 0) {
                    ((RecommendedDishFirstRevampedItemToingBoldV2) this.y).setQuantity(i6);
                }
                if ((j4 & 56) != 0) {
                    ((RecommendedDishFirstRevampedItemToingBoldV2) this.y).s(yVar2);
                    return;
                }
                return;
            case 3:
                synchronized (this) {
                    j5 = this.x;
                    this.x = 0L;
                    break;
                }
                u uVar = (u) this.z;
                if ((j5 & 63) != 0) {
                    iB2 = ((j5 & 48) == 0 || uVar == null) ? 0 : uVar.b();
                    if ((j5 & 49) == 0) {
                        z2 = false;
                    } else {
                        ObservableBoolean observableBoolean5 = uVar != null ? uVar.c2 : null;
                        R(0, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z2 = observableBoolean5.b;
                        } else {
                            z2 = false;
                        }
                    }
                    if ((j5 & 50) == 0) {
                        i7 = 0;
                    } else {
                        ObservableInt observableInt7 = uVar != null ? uVar.W1 : null;
                        R(1, observableInt7);
                        if (observableInt7 != null) {
                            i7 = observableInt7.b;
                        } else {
                            i7 = 0;
                        }
                    }
                    if ((j5 & 52) == 0) {
                        c0Var4 = null;
                    } else {
                        ObservableField observableFieldY3 = uVar != null ? uVar.Y0() : null;
                        R(2, observableFieldY3);
                        if (observableFieldY3 != null) {
                            c0Var4 = (c0) observableFieldY3.e();
                        } else {
                            c0Var4 = null;
                        }
                    }
                    if ((j5 & 56) == 0) {
                        yVar3 = null;
                    } else {
                        ObservableField observableField4 = uVar != null ? uVar.d2 : null;
                        R(3, observableField4);
                        if (observableField4 != null) {
                            yVar3 = (y) observableField4.e();
                        } else {
                            yVar3 = null;
                        }
                    }
                } else {
                    yVar3 = null;
                    iB2 = 0;
                    c0Var4 = null;
                    z2 = false;
                    i7 = 0;
                }
                if ((j5 & 52) != 0) {
                    ((RecommendedDishFirstRevampedItemToingV2) this.y).setDataModel(c0Var4);
                }
                if ((j5 & 48) != 0) {
                    c.k0((RecommendedDishFirstRevampedItemToingV2) this.y, iB2);
                }
                if ((j5 & 49) != 0) {
                    RecommendedDishFirstRevampedItemToingV2 recommendedDishFirstRevampedItemToingV2 = (RecommendedDishFirstRevampedItemToingV2) this.y;
                    recommendedDishFirstRevampedItemToingV2.getClass();
                    recommendedDishFirstRevampedItemToingV2.setPlayPriceComparisonStrip(z2);
                }
                if ((j5 & 50) != 0) {
                    ((RecommendedDishFirstRevampedItemToingV2) this.y).setQuantity(i7);
                }
                if ((j5 & 56) != 0) {
                    ((RecommendedDishFirstRevampedItemToingV2) this.y).t(yVar3);
                    return;
                }
                return;
            case 4:
                synchronized (this) {
                    j6 = this.x;
                    this.x = 0L;
                    break;
                }
                d dVar = (d) this.z;
                if ((15 & j6) != 0) {
                    if ((j6 & 13) == 0) {
                        str2 = null;
                    } else {
                        ObservableField observableField5 = dVar != null ? dVar.A1 : null;
                        R(0, observableField5);
                        if (observableField5 != null) {
                            str2 = (String) observableField5.e();
                        } else {
                            str2 = null;
                        }
                    }
                    long j16 = j6 & 14;
                    if (j16 != 0) {
                        ObservableBoolean observableBoolean6 = dVar != null ? dVar.M : null;
                        R(1, observableBoolean6);
                        boolean z10 = observableBoolean6 != null ? observableBoolean6.b : false;
                        if (j16 != 0) {
                            j6 = z10 ? j6 | 32 : j6 | 16;
                        }
                        i8 = z10 ? 0 : 8;
                        str = str2;
                    } else {
                        str = str2;
                        i8 = 0;
                    }
                } else {
                    i8 = 0;
                    str = null;
                }
                if ((j6 & 14) != 0) {
                    m.d((ImageView) this.y, i8);
                }
                if ((j6 & 13) != 0) {
                    com.google.android.play.core.splitinstall.l.K((ImageView) this.y, str, BucketKey$BucketKeyValue.MODERATE_HIGH);
                    return;
                }
                return;
            case 5:
                synchronized (this) {
                    j7 = this.x;
                    this.x = 0L;
                    break;
                }
                d dVar2 = (d) this.z;
                if ((j7 & 31) != 0) {
                    if ((j7 & 25) == 0) {
                        z4 = false;
                    } else {
                        ObservableBoolean observableBoolean7 = dVar2 != null ? dVar2.N : null;
                        R(0, observableBoolean7);
                        if (observableBoolean7 != null) {
                            z4 = observableBoolean7.b;
                        } else {
                            z4 = false;
                        }
                    }
                    if ((j7 & 26) != 0) {
                        if (dVar2 != null) {
                            fVar2 = (in.swiggy.android.commonsui.utils.f) dVar2.P.getF87262a();
                            observableField = dVar2.O;
                        } else {
                            fVar2 = null;
                            observableField = null;
                        }
                        R(1, observableField);
                        str4 = observableField != null ? (String) observableField.e() : null;
                        j8 = j7 & 28;
                        if (j8 != 0) {
                            if (dVar2 != null) {
                                observableBoolean = dVar2.L;
                            } else {
                                observableBoolean = null;
                            }
                            R(2, observableBoolean);
                            if (observableBoolean != null) {
                                z5 = observableBoolean.b;
                            } else {
                                z5 = false;
                            }
                            if (j8 != 0) {
                                if (z5) {
                                    j7 |= 64;
                                } else {
                                    j7 |= 32;
                                }
                            }
                            i9 = z5 ? 0 : 8;
                            fVar = fVar2;
                            str3 = str4;
                            z3 = z4;
                        } else {
                            z3 = z4;
                            fVar = fVar2;
                            str3 = str4;
                            i9 = 0;
                        }
                    } else {
                        fVar2 = null;
                    }
                    j8 = j7 & 28;
                    if (j8 != 0) {
                        if (dVar2 != null) {
                            observableBoolean = dVar2.L;
                        } else {
                            observableBoolean = null;
                        }
                        R(2, observableBoolean);
                        if (observableBoolean != null) {
                            z5 = observableBoolean.b;
                        } else {
                            z5 = false;
                        }
                        if (j8 != 0) {
                            if (z5) {
                                j7 |= 64;
                            } else {
                                j7 |= 32;
                            }
                        }
                        i9 = z5 ? 0 : 8;
                        fVar = fVar2;
                        str3 = str4;
                        z3 = z4;
                    } else {
                        z3 = z4;
                        fVar = fVar2;
                        str3 = str4;
                        i9 = 0;
                    }
                } else {
                    i9 = 0;
                    z3 = false;
                    str3 = null;
                    fVar = null;
                }
                if ((j7 & 25) != 0) {
                    DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) this.y;
                    dLSLottieAnimationView.getClass();
                    if (z3) {
                        dLSLottieAnimationView.m();
                    } else {
                        dLSLottieAnimationView.i();
                    }
                }
                if ((j7 & 28) != 0) {
                    m.d((DLSLottieAnimationView) this.y, i9);
                }
                if ((j7 & 26) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.u.v((DLSLottieAnimationView) this.y, str3, -1, 0, null, null, null, null, null, null, fVar, Boolean.FALSE);
                    return;
                }
                return;
            case 6:
                synchronized (this) {
                    j9 = this.x;
                    this.x = 0L;
                    break;
                }
                d dVar3 = (d) this.z;
                if ((j9 & 63) != 0) {
                    if ((j9 & 49) == 0) {
                        lifeCycleVideoViewConstants = null;
                    } else {
                        ObservableField observableField6 = dVar3 != null ? dVar3.U : null;
                        R(0, observableField6);
                        if (observableField6 != null) {
                            lifeCycleVideoViewConstants = (LifeCycleVideoViewConstants) observableField6.e();
                        } else {
                            lifeCycleVideoViewConstants = null;
                        }
                    }
                    if ((j9 & 50) != 0) {
                        ObservableField observableField7 = dVar3 != null ? dVar3.S : null;
                        R(1, observableField7);
                        zG2 = z.G(observableField7 != null ? (Boolean) observableField7.e() : null);
                    } else {
                        zG2 = false;
                    }
                    if ((j9 & 52) != 0) {
                        ObservableField observableField8 = dVar3 != null ? dVar3.T : null;
                        R(2, observableField8);
                        zG = z.G(observableField8 != null ? (Boolean) observableField8.e() : null);
                    } else {
                        zG = false;
                    }
                    exoPlayerCustomVideoModel = ((j9 & 48) == 0 || dVar3 == null) ? null : (ExoPlayerCustomVideoModel) dVar3.V.getF87262a();
                    long j17 = j9 & 56;
                    if (j17 != 0) {
                        ObservableBoolean observableBoolean8 = dVar3 != null ? dVar3.K : null;
                        R(3, observableBoolean8);
                        boolean z11 = observableBoolean8 != null ? observableBoolean8.b : false;
                        if (j17 != 0) {
                            j9 = z11 ? j9 | 128 : j9 | 64;
                        }
                        i10 = z11 ? 0 : 8;
                        z6 = zG2;
                    } else {
                        z6 = zG2;
                        i10 = 0;
                    }
                } else {
                    i10 = 0;
                    lifeCycleVideoViewConstants = null;
                    zG = false;
                    z6 = false;
                    exoPlayerCustomVideoModel = null;
                }
                if ((j9 & 48) != 0) {
                    ((ExoPlayerCustomVideoView) this.y).bindViewModel(exoPlayerCustomVideoModel);
                }
                if ((j9 & 50) != 0) {
                    ExoPlayerCustomVideoView exoPlayerCustomVideoView = (ExoPlayerCustomVideoView) this.y;
                    exoPlayerCustomVideoView.getClass();
                    exoPlayerCustomVideoView.setVideoMuted(z6);
                }
                if ((j9 & 52) != 0) {
                    ExoPlayerCustomVideoView exoPlayerCustomVideoView2 = (ExoPlayerCustomVideoView) this.y;
                    exoPlayerCustomVideoView2.getClass();
                    exoPlayerCustomVideoView2.setVideoPlaying(zG);
                }
                if ((j9 & 56) != 0) {
                    m.d((ExoPlayerCustomVideoView) this.y, i10);
                }
                if ((j9 & 49) != 0) {
                    c.I((ExoPlayerCustomVideoView) this.y, lifeCycleVideoViewConstants);
                    return;
                }
                return;
            case 7:
                synchronized (this) {
                    j10 = this.x;
                    this.x = 0L;
                    break;
                }
                b bVar = (b) this.z;
                long j18 = 96;
                long j19 = 100;
                if ((127 & j10) != 0) {
                    if ((j10 & 105) != 0) {
                        if (bVar != null) {
                            observableInt3 = bVar.f76419m;
                            observableInt2 = bVar.n;
                        } else {
                            observableInt2 = null;
                            observableInt3 = null;
                        }
                        j12 = 112;
                        R(0, observableInt3);
                        R(3, observableInt2);
                        i11 = observableInt3 != null ? observableInt3.b : 0;
                        i12 = observableInt2 != null ? observableInt2.b : 0;
                        if ((j10 & 98) == 0) {
                            i14 = 0;
                        } else {
                            if (bVar != null) {
                                observableInt = bVar.r;
                            } else {
                                observableInt = null;
                            }
                            R(1, observableInt);
                            if (observableInt != null) {
                                i14 = observableInt.b;
                            } else {
                                i14 = 0;
                            }
                        }
                        if ((j10 & 100) != 0) {
                            if (bVar != null) {
                                observableBoolean3 = bVar.J;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(2, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z9 = observableBoolean3.b;
                            } else {
                                z9 = false;
                            }
                            z7 = !z9;
                        } else {
                            z7 = false;
                        }
                        if ((j10 & 96) != 0 || bVar == null) {
                            aVar = null;
                            themeCategories2 = null;
                            fVar4 = null;
                            map2 = null;
                            hVar = null;
                            list = null;
                        } else {
                            aVar = bVar.C;
                            themeCategories2 = (ThemeCategories) bVar.L.getF87262a();
                            fVar4 = bVar.H;
                            map2 = (HashMap) bVar.f76418l.getF87262a();
                            hVar = bVar.B;
                            list = bVar.F;
                        }
                        j11 = 0;
                        if ((j10 & j12) != 0) {
                            if (bVar != null) {
                                observableBoolean2 = bVar.A;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(4, observableBoolean2);
                            if (observableBoolean2 != null) {
                                i13 = i14;
                                z8 = observableBoolean2.b;
                                themeCategories = themeCategories2;
                                fVar3 = fVar4;
                                map = map2;
                            }
                            if ((j10 & j19) != j11) {
                                c.z0((RecyclerView) this.y, z7);
                            }
                            if ((j10 & j18) != j11) {
                                in.swiggy.android.commonsui.bindingadapters.g.o0((RecyclerView) this.y, fVar3);
                                in.swiggy.android.commonsui.bindingadapters.g.v0((RecyclerView) this.y, aVar);
                                in.swiggy.android.mvvm.bindingadapters.b.C0((RecyclerView) this.y, hVar);
                                in.swiggy.android.mvvm.bindingadapters.b.M0((RecyclerView) this.y, list);
                                in.swiggy.android.mvvm.bindingadapters.b.K0((RecyclerView) this.y, map, false, false, null, null, 0, 0, null, false, themeCategories);
                            }
                            if ((j10 & j12) != j11) {
                                recyclerView = (RecyclerView) this.y;
                                recyclerView.getClass();
                                if (z8 && bVar != null) {
                                    list2 = bVar.F;
                                    list2.getClass();
                                    eVar = (e) recyclerView.getAdapter();
                                    if (eVar != null) {
                                        eVar.C(list2);
                                    }
                                }
                            }
                            if ((j10 & 105) != j11) {
                                in.swiggy.android.foodcartcommons.services.c.R((RecyclerView) this.y, i11, i12);
                            }
                            if ((j10 & 98) != j11) {
                                final RecyclerView recyclerView2 = (RecyclerView) this.y;
                                recyclerView2.getClass();
                                if (i13 != -1 || bVar == null || (layoutManager = recyclerView2.getLayoutManager()) == null || !(layoutManager instanceof LinearLayoutManager)) {
                                    return;
                                }
                                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                                int iQ = linearLayoutManager.Q();
                                if (i13 < 0 || i13 >= iQ) {
                                    return;
                                }
                                final int iB1 = linearLayoutManager.b1();
                                final int iD1 = linearLayoutManager.d1();
                                List list4 = bVar.F;
                                list4.getClass();
                                e eVar3 = (e) recyclerView2.getAdapter();
                                if (eVar3 != null) {
                                    eVar3.C(list4);
                                }
                                final boolean z12 = bVar.z;
                                int iB4 = linearLayoutManager.b1();
                                int iD2 = linearLayoutManager.d1();
                                if ((i13 >= iB4 && i13 <= iD2) || iB4 == -1 || iD2 == -1) {
                                    in.swiggy.android.instamart_widgets.di.a.J(linearLayoutManager, recyclerView2, i13, z12, iB1, iD1);
                                    return;
                                }
                                recyclerView2.u0(i13);
                                final int i16 = i13;
                                recyclerView2.post(new Runnable() { // from class: in.swiggy.android.widget.primaryfilters.internal.k
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        in.swiggy.android.instamart_widgets.di.a.J((LinearLayoutManager) layoutManager, recyclerView2, i16, z12, iB1, iD1);
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i13 = i14;
                        themeCategories = themeCategories2;
                        fVar3 = fVar4;
                        map = map2;
                    } else {
                        j12 = 112;
                        i11 = 0;
                    }
                    if ((j10 & 98) == 0) {
                        i14 = 0;
                    } else {
                        if (bVar != null) {
                            observableInt = bVar.r;
                        } else {
                            observableInt = null;
                        }
                        R(1, observableInt);
                        if (observableInt != null) {
                            i14 = observableInt.b;
                        } else {
                            i14 = 0;
                        }
                    }
                    if ((j10 & 100) != 0) {
                        if (bVar != null) {
                            observableBoolean3 = bVar.J;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(2, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z9 = observableBoolean3.b;
                        } else {
                            z9 = false;
                        }
                        z7 = !z9;
                    } else {
                        z7 = false;
                    }
                    if ((j10 & 96) != 0) {
                        aVar = null;
                        themeCategories2 = null;
                        fVar4 = null;
                        map2 = null;
                        hVar = null;
                        list = null;
                    } else {
                        aVar = null;
                        themeCategories2 = null;
                        fVar4 = null;
                        map2 = null;
                        hVar = null;
                        list = null;
                    }
                    j11 = 0;
                    if ((j10 & j12) != 0) {
                        if (bVar != null) {
                            observableBoolean2 = bVar.A;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(4, observableBoolean2);
                        if (observableBoolean2 != null) {
                            i13 = i14;
                            z8 = observableBoolean2.b;
                            themeCategories = themeCategories2;
                            fVar3 = fVar4;
                            map = map2;
                        }
                        if ((j10 & j19) != j11) {
                            c.z0((RecyclerView) this.y, z7);
                        }
                        if ((j10 & j18) != j11) {
                            in.swiggy.android.commonsui.bindingadapters.g.o0((RecyclerView) this.y, fVar3);
                            in.swiggy.android.commonsui.bindingadapters.g.v0((RecyclerView) this.y, aVar);
                            in.swiggy.android.mvvm.bindingadapters.b.C0((RecyclerView) this.y, hVar);
                            in.swiggy.android.mvvm.bindingadapters.b.M0((RecyclerView) this.y, list);
                            in.swiggy.android.mvvm.bindingadapters.b.K0((RecyclerView) this.y, map, false, false, null, null, 0, 0, null, false, themeCategories);
                        }
                        if ((j10 & j12) != j11) {
                            recyclerView = (RecyclerView) this.y;
                            recyclerView.getClass();
                            if (z8) {
                                list2 = bVar.F;
                                list2.getClass();
                                eVar = (e) recyclerView.getAdapter();
                                if (eVar != null) {
                                    eVar.C(list2);
                                }
                            }
                        }
                        if ((j10 & 105) != j11) {
                            in.swiggy.android.foodcartcommons.services.c.R((RecyclerView) this.y, i11, i12);
                        }
                        if ((j10 & 98) != j11) {
                            final RecyclerView recyclerView3 = (RecyclerView) this.y;
                            recyclerView3.getClass();
                            if (i13 != -1) {
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    }
                    i13 = i14;
                    themeCategories = themeCategories2;
                    fVar3 = fVar4;
                    map = map2;
                } else {
                    j11 = 0;
                    j18 = 96;
                    j19 = 100;
                    j12 = 112;
                    i11 = 0;
                    i12 = 0;
                    z7 = false;
                    fVar3 = null;
                    i13 = 0;
                    aVar = null;
                    hVar = null;
                    list = null;
                    map = null;
                    themeCategories = null;
                }
                z8 = false;
                if ((j10 & j19) != j11) {
                    c.z0((RecyclerView) this.y, z7);
                }
                if ((j10 & j18) != j11) {
                    in.swiggy.android.commonsui.bindingadapters.g.o0((RecyclerView) this.y, fVar3);
                    in.swiggy.android.commonsui.bindingadapters.g.v0((RecyclerView) this.y, aVar);
                    in.swiggy.android.mvvm.bindingadapters.b.C0((RecyclerView) this.y, hVar);
                    in.swiggy.android.mvvm.bindingadapters.b.M0((RecyclerView) this.y, list);
                    in.swiggy.android.mvvm.bindingadapters.b.K0((RecyclerView) this.y, map, false, false, null, null, 0, 0, null, false, themeCategories);
                }
                if ((j10 & j12) != j11) {
                    recyclerView = (RecyclerView) this.y;
                    recyclerView.getClass();
                    if (z8) {
                        list2 = bVar.F;
                        list2.getClass();
                        eVar = (e) recyclerView.getAdapter();
                        if (eVar != null) {
                            eVar.C(list2);
                        }
                    }
                }
                if ((j10 & 105) != j11) {
                    in.swiggy.android.foodcartcommons.services.c.R((RecyclerView) this.y, i11, i12);
                }
                if ((j10 & 98) != j11) {
                    final RecyclerView recyclerView4 = (RecyclerView) this.y;
                    recyclerView4.getClass();
                    if (i13 != -1) {
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 8:
                synchronized (this) {
                    j13 = this.x;
                    this.x = 0L;
                    break;
                }
                h hVar2 = (h) this.z;
                long j20 = j13 & 3;
                in.swiggy.dls.do_component_kit.digitalmenuActionWidget.datamodel.a aVar3 = (j20 == 0 || hVar2 == null) ? null : hVar2.f46406a;
                if (j20 != 0) {
                    DigitalMenuSwitchNextCategoryWidget digitalMenuSwitchNextCategoryWidget = (DigitalMenuSwitchNextCategoryWidget) this.y;
                    WeakHashMap weakHashMap = in.swiggy.android.dodigitalmenu.bindings.d.f45837a;
                    digitalMenuSwitchNextCategoryWidget.getClass();
                    if (aVar3 != null) {
                        digitalMenuSwitchNextCategoryWidget.setDataModel(aVar3);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                synchronized (this) {
                    j14 = this.x;
                    this.x = 0L;
                    break;
                }
                m0 m0Var = (m0) this.y;
                long j21 = j14 & 3;
                n nVar = (j21 == 0 || m0Var == null) ? null : (n) m0Var.f46462m.getF87262a();
                if (j21 != 0) {
                    ParentCategoryView parentCategoryView = (ParentCategoryView) this.z;
                    WeakHashMap weakHashMap2 = in.swiggy.android.dodigitalmenu.bindings.d.f45837a;
                    parentCategoryView.getClass();
                    if (nVar != null) {
                        parentCategoryView.setDataModel(nVar);
                    }
                    if (m0Var == null || nVar == null) {
                        if (m0Var != null) {
                            WeakReference weakReference = m0Var.f46461l;
                            if (weakReference != null) {
                                weakReference.clear();
                            }
                            m0Var.f46461l = null;
                            return;
                        }
                        return;
                    }
                    m0Var.f46461l = new WeakReference(parentCategoryView);
                    Context context = parentCategoryView.getContext();
                    context.getClass();
                    ParentCategoryWithTransitionEntity parentCategoryWithTransitionEntity = m0Var.f46451a;
                    CategoryInfo info2 = parentCategoryWithTransitionEntity.getData().getInfo();
                    if (info2 == null || (info = info2.getInfo()) == null) {
                        th = null;
                        list3 = EmptyList.f87280a;
                    } else {
                        List<ParentCategoryItem> list5 = info;
                        ArrayList arrayList = new ArrayList(b0.q(list5, 10));
                        int i17 = 0;
                        for (Object obj : list5) {
                            int i18 = i17 + 1;
                            if (i17 < 0) {
                                a0.p();
                                throw null;
                            }
                            ParentCategoryItem parentCategoryItem = (ParentCategoryItem) obj;
                            parentCategoryItem.getClass();
                            ItemStyle itemStyle = parentCategoryItem.getItemStyle();
                            if (itemStyle != null) {
                                displayMetrics = null;
                                in.swiggy.android.listingkit.utils.c cVar = new in.swiggy.android.listingkit.utils.c(m0Var.f46452c, itemStyle.getWidth(), itemStyle.getHeight(), new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112);
                                pair = new Pair(Integer.valueOf(cVar.d()), Integer.valueOf(cVar.c()));
                            } else {
                                displayMetrics = null;
                                Resources resources = context.getResources();
                                int iApplyDimension = (int) TypedValue.applyDimension(i15, 36.0f, resources != null ? resources.getDisplayMetrics() : null);
                                pair = new Pair(Integer.valueOf(iApplyDimension), Integer.valueOf(iApplyDimension));
                            }
                            int iIntValue = ((Number) pair.f87263a).intValue();
                            int iIntValue2 = ((Number) pair.b).intValue();
                            CategoryItemBorderStyle borderStyle = parentCategoryItem.getBorderStyle();
                            if (borderStyle != null) {
                                float height = borderStyle.getHeight();
                                Resources resources2 = context.getResources();
                                aVar2 = new in.swiggy.android.dodigitalmenu.model.a(TypedValue.applyDimension(i15, height, resources2 != null ? resources2.getDisplayMetrics() : displayMetrics), borderStyle.getColor(), Float.valueOf(borderStyle.getRadius()), Float.valueOf(borderStyle.getHeight()), Float.valueOf(borderStyle.getOpacity()), true);
                            } else {
                                aVar2 = new in.swiggy.android.dodigitalmenu.model.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, false);
                            }
                            int i19 = (int) (aVar2.f45958a * 2.0f);
                            int i20 = iIntValue + i19;
                            int i21 = iIntValue2 + i19;
                            String imageId = parentCategoryItem.getImageId();
                            if (imageId != null) {
                                int length = imageId.length();
                                String str6 = imageId;
                                if (length <= 0) {
                                    str6 = displayMetrics;
                                }
                                if (str6 != 0) {
                                    eVar2 = new in.swiggy.android.dls.imageloading.e(str6, m0Var.f46453d, m0Var.f46454e);
                                } else {
                                    eVar2 = displayMetrics;
                                }
                            } else {
                                eVar2 = displayMetrics;
                            }
                            AnalyticsData analytics = parentCategoryItem.getAnalytics();
                            if (analytics != null) {
                                String screenName = analytics.getScreenName();
                                String value = analytics.getValue();
                                if (value == null) {
                                    value = parentCategoryItem.getTitle();
                                }
                                analyticsData2 = new AnalyticsData(screenName, value, analytics.getContext(), analytics.getImpressionObjectName(), analytics.getClickObjectName(), Integer.valueOf(i17), analytics.getAttributionContext(), analytics.getExtraData());
                            } else {
                                AnalyticsData analytics2 = parentCategoryWithTransitionEntity.getData().getAnalytics();
                                if (analytics2 != null) {
                                    analyticsData2 = new AnalyticsData(analytics2.getScreenName(), parentCategoryItem.getTitle(), analytics2.getContext(), analytics2.getImpressionObjectName(), analytics2.getClickObjectName(), Integer.valueOf(i17), analytics2.getAttributionContext(), analytics2.getExtraData());
                                } else {
                                    analyticsData = displayMetrics;
                                }
                                String id = parentCategoryItem.getId();
                                String title = parentCategoryItem.getTitle();
                                textStyle = parentCategoryItem.getTextStyle();
                                if (textStyle != null || (fontName = textStyle.getFontName()) == null) {
                                    fontName = LabelFont.V2OverlineNeutralBold;
                                }
                                arrayList.add(new in.swiggy.android.dodigitalmenu.model.m(id, title, fontName, parentCategoryItem.getAction().getLink(), eVar2, iIntValue, iIntValue2, i20, i21, aVar2.b, aVar2.f45959c, aVar2.f45960d, aVar2.f45961e, aVar2.f45962f, analyticsData, i17));
                                context = context;
                                i17 = i18;
                                i15 = 1;
                            }
                            analyticsData = analyticsData2;
                            String id2 = parentCategoryItem.getId();
                            String title2 = parentCategoryItem.getTitle();
                            textStyle = parentCategoryItem.getTextStyle();
                            if (textStyle != null) {
                                fontName = LabelFont.V2OverlineNeutralBold;
                            } else {
                                fontName = LabelFont.V2OverlineNeutralBold;
                            }
                            arrayList.add(new in.swiggy.android.dodigitalmenu.model.m(id2, title2, fontName, parentCategoryItem.getAction().getLink(), eVar2, iIntValue, iIntValue2, i20, i21, aVar2.b, aVar2.f45959c, aVar2.f45960d, aVar2.f45961e, aVar2.f45962f, analyticsData, i17));
                            context = context;
                            i17 = i18;
                            i15 = 1;
                        }
                        th = null;
                        list3 = arrayList;
                    }
                    float f2 = nVar.f45996c;
                    list3.getClass();
                    in.swiggy.android.clusterwidget.databinding.g gVar = parentCategoryView.b;
                    if (gVar == null) {
                        Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                        throw th;
                    }
                    RecyclerView recyclerView5 = (RecyclerView) gVar.f31141c;
                    in.swiggy.android.customisationsheets.sheets.viewmodels.h hVar3 = new in.swiggy.android.customisationsheets.sheets.viewmodels.h(8, parentCategoryView, list3);
                    n nVar2 = parentCategoryView.f46269a;
                    in.swiggy.android.dinersone.dineoutHalfCard.e eVar4 = new in.swiggy.android.dinersone.dineoutHalfCard.e(hVar3, nVar2 != null ? nVar2.f46000g : th);
                    parentCategoryView.f46271d = eVar4;
                    in.swiggy.android.clusterwidget.databinding.g gVar2 = parentCategoryView.b;
                    if (gVar2 == null) {
                        Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                        throw th;
                    }
                    ((RecyclerView) gVar2.f31141c).setAdapter(eVar4);
                    in.swiggy.android.dinersone.dineoutHalfCard.e eVar5 = parentCategoryView.f46271d;
                    if (eVar5 != null) {
                        eVar5.f41544e = list3;
                        eVar5.h();
                    }
                    while (recyclerView5.getItemDecorationCount() > 0) {
                        recyclerView5.m0(0);
                    }
                    int i22 = (int) (f2 * parentCategoryView.getContext().getResources().getDisplayMetrics().density);
                    Context context2 = parentCategoryView.getContext();
                    context2.getClass();
                    in.swiggy.android.mvvm.l lVar2 = new in.swiggy.android.mvvm.l(context2);
                    int i23 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                    recyclerView5.h(new in.swiggy.android.commonsui.view.decorations.c(new in.swiggy.android.dodigitalmenu.view.e(lVar2, i23, i22), HorizontalListMarginDecoration$MarginStrategy.TYPE_2, i23));
                    return;
                }
                return;
            default:
                synchronized (this) {
                    j15 = this.x;
                    this.x = 0L;
                    break;
                }
                f fVar5 = (f) this.z;
                long j22 = j15 & 7;
                if (j22 == 0) {
                    str5 = null;
                } else {
                    ObservableField observableField9 = fVar5 != null ? fVar5.f46404a : null;
                    R(0, observableField9);
                    if (observableField9 != null) {
                        str5 = (String) observableField9.e();
                    } else {
                        str5 = null;
                    }
                }
                if (j22 != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.y, str5);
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
                        return this.x != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 1:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 2:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            case 3:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            case 4:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
            case 5:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            case 6:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th7) {
                        throw th7;
                    }
                }
            case 7:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th8) {
                        throw th8;
                    }
                }
            case 8:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th9) {
                        throw th9;
                    }
                }
            case 9:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th10) {
                        throw th10;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th11) {
                        throw th11;
                    }
                }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 1:
                synchronized (this) {
                    this.x = 16L;
                    break;
                }
                C();
                return;
            case 2:
                synchronized (this) {
                    this.x = 32L;
                    break;
                }
                C();
                return;
            case 3:
                synchronized (this) {
                    this.x = 32L;
                    break;
                }
                C();
                return;
            case 4:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 5:
                synchronized (this) {
                    this.x = 16L;
                    break;
                }
                C();
                return;
            case 6:
                synchronized (this) {
                    this.x = 32L;
                    break;
                }
                C();
                return;
            case 7:
                synchronized (this) {
                    this.x = 64L;
                    break;
                }
                C();
                return;
            case 8:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 9:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            default:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
        }
    }
}
