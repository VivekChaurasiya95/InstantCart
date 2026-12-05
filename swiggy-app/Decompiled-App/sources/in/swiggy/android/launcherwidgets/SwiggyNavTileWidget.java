package in.swiggy.android.launcherwidgets;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.widget.RemoteViews;
import androidx.work.impl.model.p;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.commoninterfaces.m;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarEntity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarType;
import in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieRepeatMode;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/launcherwidgets/SwiggyNavTileWidget;", "Landroid/appwidget/AppWidgetProvider;", "<init>", "()V", "launcherwidgets"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SwiggyNavTileWidget extends AppWidgetProvider {
    public static ArrayList a(in.swiggy.android.discovery.pageskeleton.datamanager.b bVar) {
        List<ListingCardEntity> listG;
        ArrayList arrayList = new ArrayList();
        if (bVar != null && (listG = ((in.swiggy.android.discovery.datamanager.c) bVar).j().g()) != null) {
            for (ListingCardEntity listingCardEntity : listG) {
                if (listingCardEntity instanceof BottomBarEntity) {
                    arrayList.add(((BottomBarEntity) listingCardEntity).getData());
                }
            }
        }
        if (arrayList.isEmpty()) {
            BottomBarType bottomBarType = BottomBarType.TYPE_INLINE;
            CTA cta = new CTA("swiggy://restaurantList", "dummy", "deeplink", null, null, null, null, null, null, null, null, null, 4088, null);
            CreativeType creativeType = CreativeType.INVALID;
            LottieRepeatMode lottieRepeatMode = LottieRepeatMode.LOTTE_REPEAT_MODE_INVALID;
            arrayList.add(new BottomBarInfo(bottomBarType, "Food", "", "", "", "", "", cta, null, null, null, null, null, false, false, creativeType, "", "", new LottieStyle(0, lottieRepeatMode), new LottieStyle(0, lottieRepeatMode), "", null, null, null, null, null, null, null, null, "", null, null, null, null, -807399936, 3, null));
        }
        return arrayList;
    }

    public static ArrayList b(ArrayList arrayList) {
        g gVar;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            gVar = g.b;
            if (!zHasNext) {
                break;
            }
            String link = ((BottomBarInfo) it.next()).getCta().getLink();
            if (link == null) {
                link = "";
            }
            if (Intrinsics.e(Uri.parse(link).getHost(), "restaurantList")) {
                arrayList2.add(gVar);
            } else if (StringsKt.K(link, "swiggy://stores/instamart", false)) {
                arrayList2.add(h.b);
            } else if (StringsKt.K(link, "swiggydiners://home", false)) {
                arrayList2.add(e.b);
            }
        }
        if (arrayList2.size() == 1 && arrayList2.contains(gVar)) {
            arrayList2.remove(gVar);
            arrayList2.add(i.b);
            arrayList2.add(f.b);
            arrayList2.add(j.b);
        }
        return arrayList2;
    }

    public static void c(Context context, AppWidgetManager appWidgetManager, int[] iArr, ArrayList arrayList) {
        List listC;
        List listC2;
        int i2;
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), d.appwidget_provider_layout);
        List listJ = a0.j(Integer.valueOf(c.image_1_parent), Integer.valueOf(c.image_2_parent), Integer.valueOf(c.image_3_parent), Integer.valueOf(c.image_4_parent));
        int size = arrayList.size();
        if (size == 1) {
            listC = z.c(Integer.valueOf(c.image_1_2));
        } else if (size != 2) {
            listC = size != 3 ? a0.j(Integer.valueOf(c.image_1), Integer.valueOf(c.image_2), Integer.valueOf(c.image_3), Integer.valueOf(c.image_4)) : a0.j(Integer.valueOf(c.image_1), Integer.valueOf(c.image_2), Integer.valueOf(c.image_4));
        } else {
            listC = a0.j(Integer.valueOf(c.image_1_2), Integer.valueOf(c.image_4_2));
        }
        if (arrayList.size() <= 2) {
            remoteViews.setViewVisibility(c.image_1, 8);
            remoteViews.setViewVisibility(c.image_4, 8);
            remoteViews.setViewVisibility(c.image_1_2, 0);
            remoteViews.setViewVisibility(c.image_4_2, 0);
        } else {
            remoteViews.setViewVisibility(c.image_1, 0);
            remoteViews.setViewVisibility(c.image_4, 0);
            remoteViews.setViewVisibility(c.image_1_2, 8);
            remoteViews.setViewVisibility(c.image_4_2, 8);
        }
        int size2 = arrayList.size();
        if (size2 == 1) {
            listC2 = z.c(Integer.valueOf(c.image_1_parent));
        } else if (size2 != 2) {
            listC2 = size2 != 3 ? a0.j(Integer.valueOf(c.image_1_parent), Integer.valueOf(c.image_2_parent), Integer.valueOf(c.image_3_parent), Integer.valueOf(c.image_4_parent)) : a0.j(Integer.valueOf(c.image_1_parent), Integer.valueOf(c.image_2_parent), Integer.valueOf(c.image_4_parent));
        } else {
            listC2 = a0.j(Integer.valueOf(c.image_1_parent), Integer.valueOf(c.image_4_parent));
        }
        List list = listC2;
        List listI0 = CollectionsKt.i0(listJ, CollectionsKt.I0(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            remoteViews.setViewVisibility(((Number) it.next()).intValue(), 0);
        }
        Iterator it2 = listI0.iterator();
        while (it2.hasNext()) {
            remoteViews.setViewVisibility(((Number) it2.next()).intValue(), 8);
        }
        List listJ2 = a0.j(Integer.valueOf(c.spacer_1_top), Integer.valueOf(c.spacer_1_bottom), Integer.valueOf(c.spacer_2_bottom), Integer.valueOf(c.spacer_2_top), Integer.valueOf(c.spacer_3_top), Integer.valueOf(c.spacer_3_bottom), Integer.valueOf(c.spacer_4_top), Integer.valueOf(c.spacer_4_bottom));
        Iterator it3 = listJ2.iterator();
        while (it3.hasNext()) {
            remoteViews.setViewVisibility(((Number) it3.next()).intValue(), 8);
        }
        if (arrayList.size() > 2) {
            Iterator it4 = listJ2.iterator();
            while (it4.hasNext()) {
                remoteViews.setViewVisibility(((Number) it4.next()).intValue(), 0);
            }
        }
        int i3 = 0;
        for (Object obj : arrayList) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                a0.p();
                throw null;
            }
            k kVar = (k) obj;
            Integer num = (Integer) CollectionsKt.W(i3, listC);
            int iIntValue = num != null ? num.intValue() : c.image_1;
            int size3 = arrayList.size();
            kVar.getClass();
            if (kVar instanceof g) {
                if (size3 == 1) {
                    i2 = b.food_2;
                } else if (size3 == 2) {
                    i2 = b.food_2;
                } else if (size3 != 3) {
                    i2 = size3 != 4 ? b.food_4 : b.food_4;
                } else {
                    i2 = b.food_3;
                }
            } else if (kVar instanceof h) {
                if (size3 == 1) {
                    i2 = b.instamart_2;
                } else if (size3 == 2) {
                    i2 = b.instamart_2;
                } else if (size3 != 3) {
                    i2 = size3 != 4 ? b.instamart_4 : b.instamart_4;
                } else {
                    i2 = b.instamart_3;
                }
            } else if (kVar instanceof e) {
                if (size3 == 1) {
                    i2 = b.dineout_2;
                } else if (size3 == 2) {
                    i2 = b.dineout_2;
                } else if (size3 != 3) {
                    i2 = size3 != 4 ? b.dineout_4 : b.dineout_4;
                } else {
                    i2 = b.dineout_3;
                }
            } else if (kVar instanceof i) {
                i2 = b.offers;
            } else if (kVar instanceof f) {
                i2 = b.favourites;
            } else {
                if (!(kVar instanceof j)) {
                    p.j();
                    return;
                }
                i2 = b.what_to_eat;
            }
            remoteViews.setImageViewResource(iIntValue, i2);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(kVar.f55409a));
            intent.putExtra("fromWidget", true);
            PendingIntent activity = PendingIntent.getActivity(context, 0, intent, 201326592);
            activity.getClass();
            remoteViews.setOnClickPendingIntent(iIntValue, activity);
            i3 = i4;
        }
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.setData(Uri.parse("swiggy://explore"));
        intent2.putExtra("fromWidget", true);
        remoteViews.setOnClickPendingIntent(c.search_bar, PendingIntent.getActivity(context, 0, intent2, 201326592));
        List listJ3 = a0.j(Integer.valueOf(c.image_1_parent), Integer.valueOf(c.image_2_parent), Integer.valueOf(c.image_3_parent), Integer.valueOf(c.image_4_parent));
        if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
            remoteViews.setInt(c.search_bar, "setBackgroundResource", b.search_background_dark);
            remoteViews.setInt(c.widget_root, "setBackgroundResource", b.widget_shape_dark);
            remoteViews.setImageViewResource(c.search_icon, b.search_icon);
            Iterator it5 = listJ3.iterator();
            while (it5.hasNext()) {
                remoteViews.setInt(((Number) it5.next()).intValue(), "setBackgroundResource", b.search_background_dark);
            }
        } else {
            remoteViews.setInt(c.search_bar, "setBackgroundResource", b.search_background);
            remoteViews.setInt(c.widget_root, "setBackgroundResource", b.widget_shape);
            remoteViews.setImageViewResource(c.search_icon, b.search_icon_dark);
            Iterator it6 = listJ3.iterator();
            while (it6.hasNext()) {
                remoteViews.setInt(((Number) it6.next()).intValue(), "setBackgroundResource", b.search_background);
            }
        }
        remoteViews.setTextColor(c.tvTitle, context.getColor(a.text_color));
        appWidgetManager.updateAppWidget(iArr, remoteViews);
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onEnabled(Context context) {
        SharedPreferences.Editor editorPutBoolean;
        super.onEnabled(context);
        Object applicationContext = context != null ? context.getApplicationContext() : null;
        m mVar = applicationContext instanceof m ? (m) applicationContext : null;
        if (mVar != null) {
            CommonAppApplication commonAppApplication = (CommonAppApplication) mVar;
            commonAppApplication.r();
            dagger.a aVar = commonAppApplication.f29224j;
            if (aVar == null) {
                Intrinsics.l("mSharedPreferences");
                throw null;
            }
            Object obj = aVar.get();
            obj.getClass();
            SharedPreferences.Editor editorEdit = ((SharedPreferences) obj).edit();
            if (editorEdit == null || (editorPutBoolean = editorEdit.putBoolean("sendWidgetImpressionEvent", true)) == null) {
                return;
            }
            editorPutBoolean.apply();
        }
    }

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        if (x.q(intent != null ? intent.getAction() : null, "android.appwidget.action.APPWIDGET_UPDATE", false)) {
            Object applicationContext = context != null ? context.getApplicationContext() : null;
            m mVar = applicationContext instanceof m ? (m) applicationContext : null;
            if (mVar == null) {
                return;
            }
            CommonAppApplication commonAppApplication = (CommonAppApplication) mVar;
            commonAppApplication.r();
            dagger.a aVar = commonAppApplication.s;
            if (aVar == null) {
                Intrinsics.l("pageSkeletonDataManager");
                throw null;
            }
            Object obj = aVar.get();
            obj.getClass();
            ArrayList arrayListB = b(a((in.swiggy.android.discovery.pageskeleton.datamanager.b) obj));
            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
            int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(context, (Class<?>) SwiggyNavTileWidget.class));
            appWidgetIds.getClass();
            c(context, appWidgetManager, appWidgetIds, arrayListB);
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        context.getClass();
        appWidgetManager.getClass();
        iArr.getClass();
        Object applicationContext = context.getApplicationContext();
        m mVar = applicationContext instanceof m ? (m) applicationContext : null;
        if (mVar != null) {
            CommonAppApplication commonAppApplication = (CommonAppApplication) mVar;
            commonAppApplication.r();
            dagger.a aVar = commonAppApplication.s;
            if (aVar == null) {
                Intrinsics.l("pageSkeletonDataManager");
                throw null;
            }
            Object obj = aVar.get();
            obj.getClass();
            c(context, appWidgetManager, iArr, b(a((in.swiggy.android.discovery.pageskeleton.datamanager.b) obj)));
        }
    }
}
