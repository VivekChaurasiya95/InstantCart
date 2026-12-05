package in.swiggy.android.feature.collection;

import android.content.Intent;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f48077a;
    public final Lazy b;

    public m0(SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar) {
        bVar.getClass();
        sharedPreferences.getClass();
        this.f48077a = sharedPreferences;
        this.b = LazyKt.lazy(new h(this, 1));
    }

    public static void a(AppCompatActivity appCompatActivity) {
        appCompatActivity.getClass();
        int i2 = CollectionActivity.M;
        Intent intent = new Intent(appCompatActivity, (Class<?>) CollectionActivity.class);
        in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.x(intent, appCompatActivity);
        intent.putExtra("fetch_hidden", true);
        appCompatActivity.startActivity(intent);
    }

    public static void b(AppCompatActivity appCompatActivity, String str, String str2, String str3) {
        appCompatActivity.getClass();
        if (str != null) {
            int i2 = CollectionActivity.M;
            Intent intent = new Intent(appCompatActivity, (Class<?>) CollectionActivity.class);
            intent.putExtra("collection_id", str);
            intent.putExtra(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str2);
            intent.putExtra("launchReferrer", str3);
            in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.x(intent, appCompatActivity);
            appCompatActivity.startActivity(intent);
        }
    }

    public static void c(AppCompatActivity appCompatActivity, String str, boolean z, String str2) {
        appCompatActivity.getClass();
        if (str != null && !z) {
            int i2 = CollectionActivity.M;
            v0.g(appCompatActivity, str, str2, null);
            return;
        }
        int i3 = CollectionActivity.M;
        Intent intent = new Intent(appCompatActivity, (Class<?>) CollectionActivity.class);
        intent.putExtra("fetch_favourites", true);
        intent.putExtra("launchReferrer", str2);
        in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.x(intent, appCompatActivity);
        appCompatActivity.startActivity(intent);
    }
}
