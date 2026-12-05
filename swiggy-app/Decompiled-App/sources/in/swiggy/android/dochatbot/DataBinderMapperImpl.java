package in.swiggy.android.dochatbot;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import defpackage.w;
import in.swiggy.android.commonapp.databinding.u3;
import in.swiggy.android.dochatbot.databinding.i;
import in.swiggy.android.dochatbot.databinding.j;
import in.swiggy.android.dochatbot.databinding.k;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends androidx.databinding.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f45512a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(11);
        f45512a = sparseIntArray;
        sparseIntArray.put(e.activity_zeus_screen, 1);
        sparseIntArray.put(e.ai_text_field, 2);
        sparseIntArray.put(e.bot_prompt_suggestion_item, 3);
        sparseIntArray.put(e.bot_summary_footer, 4);
        sparseIntArray.put(e.bot_summary_header_layout, 5);
        sparseIntArray.put(e.favorite_toast, 6);
        sparseIntArray.put(e.fragment_zeus_screen, 7);
        sparseIntArray.put(e.network_error_bot_layout, 8);
        sparseIntArray.put(e.sounds_exciting_state_text_bot, 9);
        sparseIntArray.put(e.thinking_state_text_bot, 10);
        sparseIntArray.put(e.user_message, 11);
    }

    @Override // androidx.databinding.f
    public final List a() {
        ArrayList arrayList = new ArrayList(22);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.swiggy.lynx.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.apputils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commons.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.commonsui.ui.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.dls.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.donetwork.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.doutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.gridsectionfactory.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.imCart.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.listingkit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mndutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mvvm.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.mxn_common.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.repositories.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewmodelfactoryutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.viewutils.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget.item.meals.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.android.widget_item_dinersone_restaurant_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.common_component_kit.DataBinderMapperImpl());
        arrayList.add(new in.swiggy.dls.do_component_kit.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.f
    public final z b(androidx.databinding.g gVar, View view, int i2) {
        int i3 = f45512a.get(i2);
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                switch (i3) {
                    case 1:
                        if ("layout/activity_zeus_screen_0".equals(tag)) {
                            return new in.swiggy.android.dochatbot.databinding.a(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for activity_zeus_screen is invalid. Received: "));
                        return null;
                    case 2:
                        if ("layout/ai_text_field_0".equals(tag)) {
                            return new in.swiggy.android.dochatbot.databinding.d(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for ai_text_field is invalid. Received: "));
                        return null;
                    case 3:
                        if ("layout/bot_prompt_suggestion_item_0".equals(tag)) {
                            return new in.swiggy.android.dochatbot.databinding.f(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for bot_prompt_suggestion_item is invalid. Received: "));
                        return null;
                    case 4:
                        if ("layout/bot_summary_footer_0".equals(tag)) {
                            return new in.swiggy.android.dochatbot.databinding.g(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for bot_summary_footer is invalid. Received: "));
                        return null;
                    case 5:
                        if ("layout/bot_summary_header_layout_0".equals(tag)) {
                            return new in.swiggy.android.blpathways.databinding.d(gVar, view, 28);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for bot_summary_header_layout is invalid. Received: "));
                        return null;
                    case 6:
                        if ("layout/favorite_toast_0".equals(tag)) {
                            return new in.swiggy.android.dochatbot.databinding.h(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for favorite_toast is invalid. Received: "));
                        return null;
                    case 7:
                        if ("layout/fragment_zeus_screen_0".equals(tag)) {
                            return new i(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for fragment_zeus_screen is invalid. Received: "));
                        return null;
                    case 8:
                        if ("layout/network_error_bot_layout_0".equals(tag)) {
                            return new j(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for network_error_bot_layout is invalid. Received: "));
                        return null;
                    case 9:
                        if ("layout/sounds_exciting_state_text_bot_0".equals(tag)) {
                            return new u3(gVar, view, 17);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for sounds_exciting_state_text_bot is invalid. Received: "));
                        return null;
                    case 10:
                        if ("layout/thinking_state_text_bot_0".equals(tag)) {
                            return new k(gVar, view);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for thinking_state_text_bot is invalid. Received: "));
                        return null;
                    case 11:
                        if ("layout/user_message_0".equals(tag)) {
                            return new in.swiggy.android.blpathways.databinding.d(gVar, view, 29);
                        }
                        com.google.gson.internal.c.t(w.j(tag, "The tag for user_message is invalid. Received: "));
                        return null;
                }
            }
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(androidx.databinding.g gVar, View[] viewArr, int i2) {
        if (viewArr.length != 0 && f45512a.get(i2) > 0 && viewArr[0].getTag() == null) {
            kotlinx.io.a.s("view must have a tag");
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Integer num = (Integer) a.f45513a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
