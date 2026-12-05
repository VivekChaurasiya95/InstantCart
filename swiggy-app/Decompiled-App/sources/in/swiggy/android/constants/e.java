package in.swiggy.android.constants;

import in.swiggy.android.commonsui.view.illustration.Action;
import in.swiggy.android.commonsui.view.illustration.m;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f39053a = new m("listing", "We'll be back shortly", "Our ovens need some maintenance. We'll be up and serving good food in no time.", null, "throttle");
    public static final m b = new m("instamartScreen", "Something went wrong", "Our best minds are on this, please refresh or come back later", z.c(new in.swiggy.android.commonsui.view.illustration.c("Refresh", Action.REFRESH_PAGE.getKey())), "InstamartAssets/Somethingwentwrong.png");

    public static final String a(String str) {
        if (str == null) {
            return "common";
        }
        switch (str.hashCode()) {
            case -1031059537:
                return !str.equals("store-menu-instamart") ? "common" : "instamartScreen";
            case -786681338:
                return !str.equals("payment") ? "common" : "payment";
            case 3347807:
                return !str.equals("menu") ? "common" : "menu";
            case 1208185313:
                return !str.equals("ux4-home-page") ? "common" : "listing";
            case 1251695604:
                return str.equals("restaurant-listing") ? "listing" : "common";
            case 1536904518:
                return !str.equals("checkout") ? "common" : "cart";
            default:
                return "common";
        }
    }
}
