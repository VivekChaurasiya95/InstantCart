package in.swiggy.android.tejas.commons.feature.menu.orderability.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/menu/orderability/model/OrderabilityCommunication;", "Ljava/io/Serializable;", EntityTileTextContainer.TITLE, "Lin/swiggy/android/tejas/commons/feature/menu/orderability/model/TextMessage;", "subTitle", "message", "bgInfo", "Lin/swiggy/android/tejas/commons/feature/menu/orderability/model/CustomIcon;", "isRainNudge", "", "commsStyling", "Lin/swiggy/android/tejas/commons/feature/menu/orderability/model/CommsStyling;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/menu/orderability/model/TextMessage;Lin/swiggy/android/tejas/commons/feature/menu/orderability/model/TextMessage;Lin/swiggy/android/tejas/commons/feature/menu/orderability/model/TextMessage;Lin/swiggy/android/tejas/commons/feature/menu/orderability/model/CustomIcon;ZLin/swiggy/android/tejas/commons/feature/menu/orderability/model/CommsStyling;)V", "getTitle", "()Lin/swiggy/android/tejas/commons/feature/menu/orderability/model/TextMessage;", "getSubTitle", "getMessage", "getBgInfo", "()Lin/swiggy/android/tejas/commons/feature/menu/orderability/model/CustomIcon;", "()Z", "getCommsStyling", "()Lin/swiggy/android/tejas/commons/feature/menu/orderability/model/CommsStyling;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class OrderabilityCommunication implements Serializable {
    private final CustomIcon bgInfo;
    private final CommsStyling commsStyling;
    private final boolean isRainNudge;
    private final TextMessage message;
    private final TextMessage subTitle;
    private final TextMessage title;

    public /* synthetic */ OrderabilityCommunication(TextMessage textMessage, TextMessage textMessage2, TextMessage textMessage3, CustomIcon customIcon, boolean z, CommsStyling commsStyling, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textMessage, (i2 & 2) != 0 ? null : textMessage2, (i2 & 4) != 0 ? null : textMessage3, (i2 & 8) != 0 ? null : customIcon, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? null : commsStyling);
    }

    public static /* synthetic */ OrderabilityCommunication copy$default(OrderabilityCommunication orderabilityCommunication, TextMessage textMessage, TextMessage textMessage2, TextMessage textMessage3, CustomIcon customIcon, boolean z, CommsStyling commsStyling, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textMessage = orderabilityCommunication.title;
        }
        if ((i2 & 2) != 0) {
            textMessage2 = orderabilityCommunication.subTitle;
        }
        if ((i2 & 4) != 0) {
            textMessage3 = orderabilityCommunication.message;
        }
        if ((i2 & 8) != 0) {
            customIcon = orderabilityCommunication.bgInfo;
        }
        if ((i2 & 16) != 0) {
            z = orderabilityCommunication.isRainNudge;
        }
        if ((i2 & 32) != 0) {
            commsStyling = orderabilityCommunication.commsStyling;
        }
        boolean z2 = z;
        CommsStyling commsStyling2 = commsStyling;
        return orderabilityCommunication.copy(textMessage, textMessage2, textMessage3, customIcon, z2, commsStyling2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextMessage getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextMessage getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextMessage getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CustomIcon getBgInfo() {
        return this.bgInfo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsRainNudge() {
        return this.isRainNudge;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CommsStyling getCommsStyling() {
        return this.commsStyling;
    }

    @NotNull
    public final OrderabilityCommunication copy(TextMessage title, TextMessage subTitle, TextMessage message, CustomIcon bgInfo, boolean isRainNudge, CommsStyling commsStyling) {
        return new OrderabilityCommunication(title, subTitle, message, bgInfo, isRainNudge, commsStyling);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderabilityCommunication)) {
            return false;
        }
        OrderabilityCommunication orderabilityCommunication = (OrderabilityCommunication) other;
        return Intrinsics.e(this.title, orderabilityCommunication.title) && Intrinsics.e(this.subTitle, orderabilityCommunication.subTitle) && Intrinsics.e(this.message, orderabilityCommunication.message) && Intrinsics.e(this.bgInfo, orderabilityCommunication.bgInfo) && this.isRainNudge == orderabilityCommunication.isRainNudge && Intrinsics.e(this.commsStyling, orderabilityCommunication.commsStyling);
    }

    public final CustomIcon getBgInfo() {
        return this.bgInfo;
    }

    public final CommsStyling getCommsStyling() {
        return this.commsStyling;
    }

    public final TextMessage getMessage() {
        return this.message;
    }

    public final TextMessage getSubTitle() {
        return this.subTitle;
    }

    public final TextMessage getTitle() {
        return this.title;
    }

    public int hashCode() {
        TextMessage textMessage = this.title;
        int iHashCode = (textMessage == null ? 0 : textMessage.hashCode()) * 31;
        TextMessage textMessage2 = this.subTitle;
        int iHashCode2 = (iHashCode + (textMessage2 == null ? 0 : textMessage2.hashCode())) * 31;
        TextMessage textMessage3 = this.message;
        int iHashCode3 = (iHashCode2 + (textMessage3 == null ? 0 : textMessage3.hashCode())) * 31;
        CustomIcon customIcon = this.bgInfo;
        int iC = w.c((iHashCode3 + (customIcon == null ? 0 : customIcon.hashCode())) * 31, 31, this.isRainNudge);
        CommsStyling commsStyling = this.commsStyling;
        return iC + (commsStyling != null ? commsStyling.hashCode() : 0);
    }

    public final boolean isRainNudge() {
        return this.isRainNudge;
    }

    @NotNull
    public String toString() {
        return "OrderabilityCommunication(title=" + this.title + ", subTitle=" + this.subTitle + ", message=" + this.message + ", bgInfo=" + this.bgInfo + ", isRainNudge=" + this.isRainNudge + ", commsStyling=" + this.commsStyling + ")";
    }

    public OrderabilityCommunication(TextMessage textMessage, TextMessage textMessage2, TextMessage textMessage3, CustomIcon customIcon, boolean z, CommsStyling commsStyling) {
        this.title = textMessage;
        this.subTitle = textMessage2;
        this.message = textMessage3;
        this.bgInfo = customIcon;
        this.isRainNudge = z;
        this.commsStyling = commsStyling;
    }

    public OrderabilityCommunication() {
        this(null, null, null, null, false, null, 63, null);
    }
}
