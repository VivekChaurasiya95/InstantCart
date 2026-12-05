package in.swiggy.android.tejas.im.userPrefrence;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J@\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000eR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010\u0012R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010\u0014¨\u0006'"}, d2 = {"Lin/swiggy/android/tejas/im/userPrefrence/UserListEntity;", "", "", "listName", "", "Lin/swiggy/android/tejas/im/userPrefrence/n;", "products", "Lin/swiggy/android/tejas/im/userPrefrence/Action;", "action", "Lin/swiggy/android/tejas/im/userPrefrence/ListType;", "listType", "<init>", "(Ljava/lang/String;Ljava/util/List;Lin/swiggy/android/tejas/im/userPrefrence/Action;Lin/swiggy/android/tejas/im/userPrefrence/ListType;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "()Lin/swiggy/android/tejas/im/userPrefrence/Action;", "component4", "()Lin/swiggy/android/tejas/im/userPrefrence/ListType;", "copy", "(Ljava/lang/String;Ljava/util/List;Lin/swiggy/android/tejas/im/userPrefrence/Action;Lin/swiggy/android/tejas/im/userPrefrence/ListType;)Lin/swiggy/android/tejas/im/userPrefrence/UserListEntity;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getListName", "Ljava/util/List;", "getProducts", "Lin/swiggy/android/tejas/im/userPrefrence/Action;", "getAction", "Lin/swiggy/android/tejas/im/userPrefrence/ListType;", "getListType", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class UserListEntity {

    @SerializedName("action")
    @NotNull
    private final Action action;

    @SerializedName("list_name")
    @NotNull
    private final String listName;

    @SerializedName("list_type")
    private final ListType listType;

    @SerializedName("products")
    @NotNull
    private final List<n> products;

    public UserListEntity(@NotNull String str, @NotNull List<n> list, @NotNull Action action, ListType listType) {
        str.getClass();
        list.getClass();
        action.getClass();
        this.listName = str;
        this.products = list;
        this.action = action;
        this.listType = listType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserListEntity copy$default(UserListEntity userListEntity, String str, List list, Action action, ListType listType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = userListEntity.listName;
        }
        if ((i2 & 2) != 0) {
            list = userListEntity.products;
        }
        if ((i2 & 4) != 0) {
            action = userListEntity.action;
        }
        if ((i2 & 8) != 0) {
            listType = userListEntity.listType;
        }
        return userListEntity.copy(str, list, action, listType);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getListName() {
        return this.listName;
    }

    @NotNull
    public final List<n> component2() {
        return this.products;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ListType getListType() {
        return this.listType;
    }

    @NotNull
    public final UserListEntity copy(@NotNull String listName, @NotNull List<n> products, @NotNull Action action, ListType listType) {
        listName.getClass();
        products.getClass();
        action.getClass();
        return new UserListEntity(listName, products, action, listType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserListEntity)) {
            return false;
        }
        UserListEntity userListEntity = (UserListEntity) other;
        return Intrinsics.e(this.listName, userListEntity.listName) && Intrinsics.e(this.products, userListEntity.products) && this.action == userListEntity.action && this.listType == userListEntity.listType;
    }

    @NotNull
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    public final String getListName() {
        return this.listName;
    }

    public final ListType getListType() {
        return this.listType;
    }

    @NotNull
    public final List<n> getProducts() {
        return this.products;
    }

    public int hashCode() {
        int iHashCode = (this.action.hashCode() + androidx.camera.camera2.internal.l.d(this.listName.hashCode() * 31, 31, this.products)) * 31;
        ListType listType = this.listType;
        return iHashCode + (listType == null ? 0 : listType.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.listName;
        List<n> list = this.products;
        Action action = this.action;
        ListType listType = this.listType;
        StringBuilder sbQ = a1.q("UserListEntity(listName=", str, ", products=", list, ", action=");
        sbQ.append(action);
        sbQ.append(", listType=");
        sbQ.append(listType);
        sbQ.append(")");
        return sbQ.toString();
    }

    public /* synthetic */ UserListEntity(String str, List list, Action action, ListType listType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, action, (i2 & 8) != 0 ? null : listType);
    }
}
