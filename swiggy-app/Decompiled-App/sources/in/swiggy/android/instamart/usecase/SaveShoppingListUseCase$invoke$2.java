package in.swiggy.android.instamart.usecase;

import defpackage.e;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.im.userPrefrence.SavedUserListEntity;
import in.swiggy.android.tejas.im.userPrefrence.UserListEntity;
import in.swiggy.android.tejas.im.userPrefrence.UserPreferenceEntity;
import in.swiggy.android.tejas.im.userPrefrence.UserWishlistEntity;
import in.swiggy.android.tejas.im.userPrefrence.f;
import in.swiggy.android.tejas.im.userPrefrence.g;
import in.swiggy.android.tejas.im.userPrefrence.h;
import in.swiggy.android.tejas.im.userPrefrence.i;
import in.swiggy.android.tejas.im.userPrefrence.l;
import in.swiggy.android.tejas.im.userPrefrence.m;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.usecase.SaveShoppingListUseCase$invoke$2", f = "SaveShoppingListUseCase.kt", l = {37}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/tejas/im/userPrefrence/h;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/tejas/im/userPrefrence/h;"}, k = 3, mv = {2, 2, 0})
final class SaveShoppingListUseCase$invoke$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super h>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f54160a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f54161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f54162d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveShoppingListUseCase$invoke$2(l lVar, d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f54161c = lVar;
        this.f54162d = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SaveShoppingListUseCase$invoke$2(this.f54161c, this.f54162d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SaveShoppingListUseCase$invoke$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00e1 A[Catch: Exception -> 0x0015, TryCatch #0 {Exception -> 0x0015, blocks: (B:6:0x0010, B:53:0x00d9, B:55:0x00e1, B:57:0x00e9, B:59:0x00ef, B:61:0x00ff, B:64:0x0109, B:66:0x0110, B:69:0x011c, B:74:0x012a, B:77:0x0132, B:79:0x013a, B:80:0x013e, B:82:0x0146, B:84:0x014c, B:89:0x015d), top: B:95:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00e9 A[Catch: Exception -> 0x0015, TryCatch #0 {Exception -> 0x0015, blocks: (B:6:0x0010, B:53:0x00d9, B:55:0x00e1, B:57:0x00e9, B:59:0x00ef, B:61:0x00ff, B:64:0x0109, B:66:0x0110, B:69:0x011c, B:74:0x012a, B:77:0x0132, B:79:0x013a, B:80:0x013e, B:82:0x0146, B:84:0x014c, B:89:0x015d), top: B:95:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00ef A[Catch: Exception -> 0x0015, TryCatch #0 {Exception -> 0x0015, blocks: (B:6:0x0010, B:53:0x00d9, B:55:0x00e1, B:57:0x00e9, B:59:0x00ef, B:61:0x00ff, B:64:0x0109, B:66:0x0110, B:69:0x011c, B:74:0x012a, B:77:0x0132, B:79:0x013a, B:80:0x013e, B:82:0x0146, B:84:0x014c, B:89:0x015d), top: B:95:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ff A[Catch: Exception -> 0x0015, TryCatch #0 {Exception -> 0x0015, blocks: (B:6:0x0010, B:53:0x00d9, B:55:0x00e1, B:57:0x00e9, B:59:0x00ef, B:61:0x00ff, B:64:0x0109, B:66:0x0110, B:69:0x011c, B:74:0x012a, B:77:0x0132, B:79:0x013a, B:80:0x013e, B:82:0x0146, B:84:0x014c, B:89:0x015d), top: B:95:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0106  */
    /* JADX WARN: Code duplicated, block: B:69:0x011c A[Catch: Exception -> 0x0015, TryCatch #0 {Exception -> 0x0015, blocks: (B:6:0x0010, B:53:0x00d9, B:55:0x00e1, B:57:0x00e9, B:59:0x00ef, B:61:0x00ff, B:64:0x0109, B:66:0x0110, B:69:0x011c, B:74:0x012a, B:77:0x0132, B:79:0x013a, B:80:0x013e, B:82:0x0146, B:84:0x014c, B:89:0x015d), top: B:95:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0126  */
    /* JADX WARN: Code duplicated, block: B:73:0x0129  */
    /* JADX WARN: Code duplicated, block: B:76:0x0130 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0132 A[Catch: Exception -> 0x0015, TryCatch #0 {Exception -> 0x0015, blocks: (B:6:0x0010, B:53:0x00d9, B:55:0x00e1, B:57:0x00e9, B:59:0x00ef, B:61:0x00ff, B:64:0x0109, B:66:0x0110, B:69:0x011c, B:74:0x012a, B:77:0x0132, B:79:0x013a, B:80:0x013e, B:82:0x0146, B:84:0x014c, B:89:0x015d), top: B:95:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x013a A[Catch: Exception -> 0x0015, TryCatch #0 {Exception -> 0x0015, blocks: (B:6:0x0010, B:53:0x00d9, B:55:0x00e1, B:57:0x00e9, B:59:0x00ef, B:61:0x00ff, B:64:0x0109, B:66:0x0110, B:69:0x011c, B:74:0x012a, B:77:0x0132, B:79:0x013a, B:80:0x013e, B:82:0x0146, B:84:0x014c, B:89:0x015d), top: B:95:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0146 A[Catch: Exception -> 0x0015, TryCatch #0 {Exception -> 0x0015, blocks: (B:6:0x0010, B:53:0x00d9, B:55:0x00e1, B:57:0x00e9, B:59:0x00ef, B:61:0x00ff, B:64:0x0109, B:66:0x0110, B:69:0x011c, B:74:0x012a, B:77:0x0132, B:79:0x013a, B:80:0x013e, B:82:0x0146, B:84:0x014c, B:89:0x015d), top: B:95:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x014c A[Catch: Exception -> 0x0015, TryCatch #0 {Exception -> 0x0015, blocks: (B:6:0x0010, B:53:0x00d9, B:55:0x00e1, B:57:0x00e9, B:59:0x00ef, B:61:0x00ff, B:64:0x0109, B:66:0x0110, B:69:0x011c, B:74:0x012a, B:77:0x0132, B:79:0x013a, B:80:0x013e, B:82:0x0146, B:84:0x014c, B:89:0x015d), top: B:95:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0159  */
    /* JADX WARN: Code duplicated, block: B:88:0x015c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Integer numValueOf;
        UserListEntity userListEntity;
        Response response;
        String str2;
        m mVar;
        in.swiggy.android.tejas.im.userPrefrence.a aVar;
        List entityPreferences;
        i iVar;
        d dVar = this.f54162d;
        dagger.a aVar2 = dVar.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 != 0) {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = this.f54160a;
            try {
                kotlin.l.b(obj);
                response = (Response) obj;
                if (response.isSuccessful()) {
                    String strMessage = response.message();
                    strMessage.getClass();
                    str2 = StringsKt.T(strMessage) ? null : strMessage;
                    if (str2 == null) {
                        str2 = str;
                    }
                    return new in.swiggy.android.tejas.im.userPrefrence.e(str2);
                }
                mVar = (m) response.body();
                if (mVar == null) {
                    return new in.swiggy.android.tejas.im.userPrefrence.e(str);
                }
                aVar = (in.swiggy.android.tejas.im.userPrefrence.a) CollectionsKt.firstOrNull(mVar.getFailedUpdates());
                entityPreferences = mVar.getEntityPreferences();
                if (entityPreferences != null) {
                    iVar = (i) CollectionsKt.firstOrNull(entityPreferences);
                } else {
                    iVar = null;
                }
                if (aVar == null && aVar.getStatusCode() == 6) {
                    return new g(aVar.getErrorMessage());
                }
                if (aVar != null) {
                    if (iVar != null) {
                        return new in.swiggy.android.tejas.im.userPrefrence.e(str);
                    }
                    SavedUserListEntity entity = iVar.getEntity();
                    return new f(String.valueOf(entity != null ? entity.getListId() : null));
                }
                String errorMessage = aVar.getErrorMessage();
                str2 = StringsKt.T(errorMessage) ? null : errorMessage;
                if (str2 == null) {
                    str2 = str;
                }
                return new in.swiggy.android.tejas.im.userPrefrence.e(str2);
            } catch (Exception e2) {
                e = e2;
                w.l("SaveShoppingListUseCase", e);
                return new in.swiggy.android.tejas.im.userPrefrence.e(str);
            }
        }
        kotlin.l.b(obj);
        l lVar = this.f54161c;
        List<UserPreferenceEntity> entities = lVar.getEntities();
        ArrayList<String> arrayList = new ArrayList();
        for (UserPreferenceEntity userPreferenceEntity : entities) {
            UserWishlistEntity userWishlistEntity = userPreferenceEntity instanceof UserWishlistEntity ? (UserWishlistEntity) userPreferenceEntity : null;
            String listName = (userWishlistEntity == null || (userListEntity = userWishlistEntity.getUserListEntity()) == null) ? null : userListEntity.getListName();
            if (listName != null) {
                arrayList.add(listName);
            }
        }
        for (String str3 : arrayList) {
            if (StringsKt.T(str3)) {
                numValueOf = Integer.valueOf(in.swiggy.android.instamart.f.validation_error_blank_name);
            } else if (str3.length() > 30) {
                numValueOf = Integer.valueOf(in.swiggy.android.instamart.f.validation_error_name_too_long);
            } else if (StringsKt.K(str3, "wishlist", true)) {
                numValueOf = Integer.valueOf(in.swiggy.android.instamart.f.validation_error_contains_wishlist);
            } else {
                numValueOf = !androidx.compose.ui.unit.a.C("^[a-zA-Z0-9\\s]*$", str3) ? Integer.valueOf(in.swiggy.android.instamart.f.validation_error_invalid_characters) : null;
            }
            String string = numValueOf != null ? ((k) aVar2.get()).getString(numValueOf.intValue()) : null;
            if (string != null) {
                return new g(string);
            }
        }
        String string2 = ((k) aVar2.get()).getString(in.swiggy.android.instamart.f.save_shopping_list_default_error);
        try {
            in.swiggy.android.tejas.im.userPrefrence.k kVar = dVar.f54168a;
            this.f54160a = string2;
            this.b = 1;
            obj = kVar.a(lVar, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            str = string2;
            response = (Response) obj;
            if (response.isSuccessful()) {
                String strMessage2 = response.message();
                strMessage2.getClass();
                if (StringsKt.T(strMessage2)) {
                }
                if (str2 == null) {
                    str2 = str;
                }
                return new in.swiggy.android.tejas.im.userPrefrence.e(str2);
            }
            mVar = (m) response.body();
            if (mVar == null) {
                return new in.swiggy.android.tejas.im.userPrefrence.e(str);
            }
            aVar = (in.swiggy.android.tejas.im.userPrefrence.a) CollectionsKt.firstOrNull(mVar.getFailedUpdates());
            entityPreferences = mVar.getEntityPreferences();
            if (entityPreferences != null) {
                iVar = (i) CollectionsKt.firstOrNull(entityPreferences);
            } else {
                iVar = null;
            }
            if (aVar == null) {
            }
            if (aVar != null) {
                if (iVar != null) {
                    return new in.swiggy.android.tejas.im.userPrefrence.e(str);
                }
                SavedUserListEntity entity2 = iVar.getEntity();
                return new f(String.valueOf(entity2 != null ? entity2.getListId() : null));
            }
            String errorMessage2 = aVar.getErrorMessage();
            if (StringsKt.T(errorMessage2)) {
            }
            if (str2 == null) {
                str2 = str;
            }
            return new in.swiggy.android.tejas.im.userPrefrence.e(str2);
        } catch (Exception e3) {
            e = e3;
            str = string2;
            w.l("SaveShoppingListUseCase", e);
            return new in.swiggy.android.tejas.im.userPrefrence.e(str);
        }
    }
}
