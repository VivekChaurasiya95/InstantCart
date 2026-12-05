package com.moengage.richnotification.internal.builder;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.format.DateFormat;
import android.widget.ImageView;
import android.widget.RemoteViews;
import androidx.appcompat.app.d0;
import com.moengage.core.internal.model.t;
import java.util.Calendar;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f24798a;
    public final androidx.profileinstaller.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moengage.pushbase.internal.model.b f24799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f24800d;

    public h(Context context, androidx.profileinstaller.a aVar, com.moengage.pushbase.internal.model.b bVar, t tVar, int i2) {
        context.getClass();
        bVar.getClass();
        tVar.getClass();
        switch (i2) {
            case 1:
                this.f24798a = context;
                this.b = aVar;
                this.f24799c = bVar;
                this.f24800d = tVar;
                break;
            default:
                this.f24798a = context;
                this.b = aVar;
                this.f24799c = bVar;
                this.f24800d = tVar;
                break;
        }
    }

    public void a(boolean z, androidx.profileinstaller.a aVar, RemoteViews remoteViews, k kVar, boolean z2) {
        androidx.browser.customtabs.d dVar = (androidx.browser.customtabs.d) aVar.f11314g;
        if (dVar == null) {
            return;
        }
        if (!((List) dVar.f899f).isEmpty() && z2) {
            remoteViews.setInt(com.moengage.richnotification.b.message, "setMaxLines", 2);
        } else if (!((List) dVar.f898e).isEmpty() || z) {
            remoteViews.setInt(com.moengage.richnotification.b.message, "setMaxLines", 9);
        } else {
            remoteViews.setInt(com.moengage.richnotification.b.message, "setMaxLines", 11);
        }
        kVar.e(remoteViews, com.moengage.richnotification.b.expandedRootView, aVar, this.f24799c);
    }

    public void b(k kVar, RemoteViews remoteViews, boolean z) throws JSONException {
        androidx.profileinstaller.a aVar = this.b;
        String str = (String) aVar.f11315h;
        com.moengage.pushbase.internal.model.b bVar = this.f24799c;
        com.moengage.pushbase.model.d dVar = bVar.f24696a;
        t tVar = this.f24800d;
        boolean zA = d0.A(dVar, tVar);
        com.moengage.core.internal.initialisation.d dVar2 = tVar.b;
        Context context = this.f24798a;
        if (zA) {
            int i2 = com.moengage.richnotification.b.closeButton;
            com.moengage.campaigns.core.model.c cVar = bVar.f24696a.f24762j.f24734m;
            String str2 = cVar != null ? cVar.f23919a : null;
            str.getClass();
            remoteViews.setImageViewResource(i2, "darkGrey".equals(str) ? com.moengage.richnotification.a.moe_rich_push_dark_cross : com.moengage.richnotification.a.moe_rich_push_light_cross);
            remoteViews.setViewVisibility(i2, 0);
            remoteViews.setContentDescription(com.moengage.richnotification.b.closeButton, str2);
            k.c(remoteViews, context, bVar);
        }
        com.moengage.richnotification.internal.models.g gVar = (com.moengage.richnotification.internal.models.g) aVar.f11316i;
        if (z) {
            remoteViews.setViewVisibility(com.moengage.richnotification.b.appInfo, 0);
            remoteViews.setImageViewResource(com.moengage.richnotification.b.smallIcon, dVar2.f().b.f23948a);
            context.getClass();
            if (dVar2.f().b.f23949c > 0) {
                remoteViews.setInt(com.moengage.richnotification.b.smallIcon, "setColorFilter", context.getResources().getColor(dVar2.f().b.f23949c));
            }
            int i3 = com.moengage.richnotification.b.time;
            CharSequence charSequence = DateFormat.format("hh:mm aaa", Calendar.getInstance().getTime());
            charSequence.getClass();
            remoteViews.setTextViewText(i3, (String) charSequence);
            remoteViews.setTextViewText(com.moengage.richnotification.b.appName, in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.p(context));
            k.q(remoteViews, gVar);
            remoteViews.setImageViewResource(com.moengage.richnotification.b.separatorTime, Intrinsics.e(str, "darkGrey") ? com.moengage.richnotification.a.moe_rich_push_dark_separator : com.moengage.richnotification.a.moe_rich_push_light_separator);
        }
    }

    public boolean c(Context context, com.moengage.pushbase.internal.model.b bVar, androidx.profileinstaller.a aVar, k kVar, RemoteViews remoteViews, com.moengage.richnotification.internal.models.h hVar, com.moengage.richnotification.internal.models.a aVar2) throws JSONException {
        int i2;
        Bitmap bitmapO = in.swiggy.android.swiggylynx.utils.f.o(this.f24800d.b.d().f23938d, hVar.f24843c);
        if (bitmapO == null) {
            return false;
        }
        if (!in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l()) {
            i2 = com.moengage.richnotification.b.imageBanner;
        } else if (hVar.f24828g == ImageView.ScaleType.CENTER_CROP) {
            k.r(kVar, remoteViews, com.moengage.richnotification.b.centerCropImage);
            i2 = com.moengage.richnotification.b.centerCropImage;
        } else {
            i2 = com.moengage.richnotification.b.centerInsideImage;
        }
        int i3 = i2;
        remoteViews.setImageViewBitmap(i3, bitmapO);
        remoteViews.setViewVisibility(i3, 0);
        kVar.d(context, bVar, aVar, remoteViews, hVar, aVar2, i3, com.moengage.richnotification.b.card);
        com.moengage.campaigns.core.model.c cVar = hVar.f24846f;
        remoteViews.setContentDescription(i3, cVar != null ? cVar.f23919a : null);
        return true;
    }

    public void d(androidx.profileinstaller.a aVar, RemoteViews remoteViews, k kVar, boolean z) {
        androidx.browser.customtabs.d dVar = (androidx.browser.customtabs.d) aVar.f11314g;
        if (dVar == null) {
            return;
        }
        if (!((List) dVar.f899f).isEmpty() && z) {
            remoteViews.setBoolean(com.moengage.richnotification.b.message, "setSingleLine", true);
            remoteViews.setInt(com.moengage.richnotification.b.message, "setMaxLines", 1);
        } else if (((List) dVar.f898e).isEmpty()) {
            remoteViews.setBoolean(com.moengage.richnotification.b.message, "setSingleLine", false);
            remoteViews.setInt(com.moengage.richnotification.b.message, "setMaxLines", 13);
        } else {
            remoteViews.setBoolean(com.moengage.richnotification.b.message, "setSingleLine", false);
            remoteViews.setInt(com.moengage.richnotification.b.message, "setMaxLines", 10);
        }
        kVar.p(this.f24798a, remoteViews, aVar, this.f24799c);
    }

    public RemoteViews e() {
        boolean zL = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l();
        t tVar = this.f24800d;
        Context context = this.f24798a;
        return zL ? new RemoteViews(context.getPackageName(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.r(com.moengage.richnotification.c.moe_rich_push_image_banner_collapsed_small_layout_decorated_style, com.moengage.richnotification.c.moe_rich_push_image_banner_collapsed_layout_decorated_style, tVar)) : new RemoteViews(context.getPackageName(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.y(com.moengage.richnotification.c.moe_rich_push_image_banner_collapsed, com.moengage.richnotification.c.moe_rich_push_image_banner_collapsed_layout_big, tVar));
    }

    public RemoteViews f() {
        boolean zL = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l();
        t tVar = this.f24800d;
        Context context = this.f24798a;
        return zL ? new RemoteViews(context.getPackageName(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.r(com.moengage.richnotification.c.moe_rich_push_stylized_basic_collapsed_small_layout_decorated_style, com.moengage.richnotification.c.moe_rich_push_stylized_basic_collapsed_layout_decorated_style, tVar)) : new RemoteViews(context.getPackageName(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.y(com.moengage.richnotification.c.moe_rich_push_stylized_basic_collapsed, com.moengage.richnotification.c.moe_rich_push_stylized_basic_collapsed_layout_big, tVar));
    }

    public RemoteViews g(boolean z) {
        boolean zL = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l();
        Context context = this.f24798a;
        if (zL) {
            return z ? new RemoteViews(context.getPackageName(), com.moengage.richnotification.c.moe_rich_push_image_banner_expanded_layout_decorated_style_with_dismiss) : new RemoteViews(context.getPackageName(), com.moengage.richnotification.c.moe_rich_push_image_banner_expanded_layout_decorated_style);
        }
        return new RemoteViews(context.getPackageName(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.y(com.moengage.richnotification.c.moe_rich_push_image_banner_expanded, com.moengage.richnotification.c.moe_rich_push_image_banner_expanded_layout_big, this.f24800d));
    }

    public RemoteViews h(boolean z) {
        boolean zL = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l();
        Context context = this.f24798a;
        if (zL) {
            return z ? new RemoteViews(context.getPackageName(), com.moengage.richnotification.c.moe_rich_push_image_banner_text_expanded_layout_decorated_style_with_dismiss) : new RemoteViews(context.getPackageName(), com.moengage.richnotification.c.moe_rich_push_image_banner_text_expanded_layout_decorated_style);
        }
        return new RemoteViews(context.getPackageName(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.y(com.moengage.richnotification.c.moe_rich_push_image_banner_text_expanded, com.moengage.richnotification.c.moe_rich_push_image_banner_text_expanded_layout_big, this.f24800d));
    }

    public RemoteViews i(boolean z, boolean z2) {
        boolean zL = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l();
        Context context = this.f24798a;
        if (zL) {
            return (z || z2) ? new RemoteViews(context.getPackageName(), com.moengage.richnotification.c.moe_rich_push_stylized_basic_big_picture_with_action_button_decorated_style) : new RemoteViews(context.getPackageName(), com.moengage.richnotification.c.moe_rich_push_stylized_basic_big_picture_without_action_button_decorated_style);
        }
        t tVar = this.f24800d;
        return z ? new RemoteViews(context.getPackageName(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.y(com.moengage.richnotification.c.moe_rich_push_stylized_basic_big_picture_with_action_button, com.moengage.richnotification.c.moe_rich_push_stylized_basic_big_picture_with_action_button_layout_big, tVar)) : new RemoteViews(context.getPackageName(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.y(com.moengage.richnotification.c.moe_rich_push_stylized_basic_big_picture_without_action_button, com.moengage.richnotification.c.moe_rich_push_stylized_basic_big_picture_without_action_button_layout_big, tVar));
    }

    public int j(boolean z) {
        t tVar = this.f24800d;
        if (z) {
            return in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.E(tVar.b().f24497e) ? 100 : 64;
        }
        return in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.E(tVar.b().f24497e) ? 286 : 256;
    }
}
