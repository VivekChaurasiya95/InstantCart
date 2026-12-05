package in.swiggy.android.swiggylynx.plugin.menulistplugin;

import com.swiggy.lynx.plugin.d;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.menulet.CurationCollectionPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.menulet.ShowMenuletPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.menulet.UpdateMenuItemListPayload;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ a f65414a = new a();
    public static final d b = new d("SHARE_COLLECTION_INFORMATION", CurationCollectionPayload.INSTANCE.serializer());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f65415c = new d("UPDATE_MENU_ITEM_LIST", UpdateMenuItemListPayload.INSTANCE.serializer());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f65416d = new d("SHOW_MENULET", ShowMenuletPayload.INSTANCE.serializer());
}
