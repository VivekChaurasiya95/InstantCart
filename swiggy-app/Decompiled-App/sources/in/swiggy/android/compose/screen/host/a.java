package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.mlkit.genai.common.GenAiException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34615a;

    public /* synthetic */ a(int i2) {
        this.f34615a = i2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        Boolean boolValueOf;
        switch (this.f34615a) {
            case 0:
                parcel.getClass();
                int i2 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i2);
                int iA = 0;
                while (iA != i2) {
                    iA = com.swiggy.gandalf.widgets.v2.h.a(ActionButton.CREATOR, parcel, arrayList, iA, 1);
                }
                return new ActionBarCard(arrayList);
            case 1:
                parcel.getClass();
                return new ActionButton(parcel.readInt() != 0, ActionType.valueOf(parcel.readString()), parcel.readString());
            case 2:
                parcel.getClass();
                return new CornerRadius(parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat());
            case 3:
                parcel.getClass();
                GiftCardPreviewCard giftCardPreviewCardCreateFromParcel = GiftCardPreviewCard.CREATOR.createFromParcel(parcel);
                ThemeSelectorCard themeSelectorCardCreateFromParcel = ThemeSelectorCard.CREATOR.createFromParcel(parcel);
                RecipientToggleCard recipientToggleCardCreateFromParcel = RecipientToggleCard.CREATOR.createFromParcel(parcel);
                MobileNumberCard mobileNumberCardCreateFromParcel = MobileNumberCard.CREATOR.createFromParcel(parcel);
                MessageCard messageCardCreateFromParcel = MessageCard.CREATOR.createFromParcel(parcel);
                ActionBarCard actionBarCardCreateFromParcel = ActionBarCard.CREATOR.createFromParcel(parcel);
                int i3 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i3);
                int iA2 = 0;
                while (iA2 != i3) {
                    iA2 = com.swiggy.gandalf.widgets.v2.h.a(ThemeMap.CREATOR, parcel, arrayList2, iA2, 1);
                }
                return new CustomizeItemWidget(giftCardPreviewCardCreateFromParcel, themeSelectorCardCreateFromParcel, recipientToggleCardCreateFromParcel, mobileNumberCardCreateFromParcel, messageCardCreateFromParcel, actionBarCardCreateFromParcel, arrayList2);
            case 4:
                parcel.getClass();
                String string = parcel.readString();
                String string2 = parcel.readString();
                return new DocPreviewRouteItem(parcel.readInt(), parcel.readInt(), parcel.readLong(), string, string2, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
            case 5:
                parcel.getClass();
                return new DocUploadStatusRouteItem(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString());
            case 6:
                parcel.getClass();
                return new GiftCardOrdersRoute(parcel.readString(), parcel.readString(), parcel.readString());
            case 7:
                parcel.getClass();
                return new GiftCardPreviewCard(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong());
            case 8:
                parcel.getClass();
                return new Header(parcel.readString());
            case 9:
                parcel.getClass();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                String string17 = parcel.readString();
                String string18 = parcel.readString();
                String string19 = parcel.readString();
                int i4 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i4);
                int i5 = 0;
                while (i5 != i4) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                    i5++;
                    i4 = i4;
                }
                int i6 = parcel.readInt();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(i6);
                int i7 = 0;
                while (i7 != i6) {
                    linkedHashMap2.put(parcel.readString(), parcel.readString());
                    i7++;
                    i6 = i6;
                    linkedHashMap = linkedHashMap;
                }
                LinkedHashMap linkedHashMap3 = linkedHashMap;
                int i8 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i8);
                int i9 = 0;
                while (i9 != i8) {
                    int i10 = i8;
                    int i11 = parcel.readInt();
                    LinkedHashMap linkedHashMap4 = linkedHashMap2;
                    LinkedHashMap linkedHashMap5 = new LinkedHashMap(i11);
                    int i12 = i9;
                    int i13 = 0;
                    while (i13 != i11) {
                        linkedHashMap5.put(parcel.readString(), parcel.readString());
                        i13++;
                        i11 = i11;
                    }
                    arrayList3.add(linkedHashMap5);
                    i9 = i12 + 1;
                    i8 = i10;
                    linkedHashMap2 = linkedHashMap4;
                }
                return new InstamartDiscoveryLandingEntity(string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14, string15, string16, string17, string18, string19, linkedHashMap3, linkedHashMap2, arrayList3);
            case 10:
                parcel.getClass();
                return new InstamartDiscoveryLandingRoute(InstamartDiscoveryLandingEntity.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString());
            case 11:
                parcel.getClass();
                String string20 = parcel.readString();
                String string21 = parcel.readString();
                int i14 = parcel.readInt();
                ArrayList arrayList4 = new ArrayList(i14);
                int iA3 = 0;
                while (iA3 != i14) {
                    iA3 = com.swiggy.gandalf.widgets.v2.h.a(DocPreviewRouteItem.CREATOR, parcel, arrayList4, iA3, 1);
                }
                int i15 = parcel.readInt();
                ArrayList arrayList5 = new ArrayList(i15);
                int iA4 = 0;
                while (iA4 != i15) {
                    iA4 = com.swiggy.gandalf.widgets.v2.h.a(DocUploadStatusRouteItem.CREATOR, parcel, arrayList5, iA4, 1);
                }
                return new InstamartPrintPreviewRoute(string20, string21, arrayList4, arrayList5, parcel.readString(), parcel.readString());
            case 12:
                parcel.getClass();
                return new InstamartPrintUploadRoute(parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), parcel.readString());
            case 13:
                parcel.getClass();
                return new LandingCollectionRoute(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString(), parcel.readInt() != 0, parcel.readString(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readString(), parcel.readString(), parcel.readString());
            case 14:
                parcel.getClass();
                String string22 = parcel.readString();
                String string23 = parcel.readString();
                String string24 = parcel.readString();
                String string25 = parcel.readString();
                boolean z = parcel.readInt() != 0;
                String string26 = parcel.readString();
                String string27 = parcel.readString();
                String string28 = parcel.readString();
                String string29 = parcel.readString();
                String string30 = parcel.readString();
                String string31 = parcel.readString();
                String string32 = parcel.readString();
                String string33 = parcel.readString();
                String string34 = parcel.readString();
                String string35 = parcel.readString();
                String string36 = parcel.readString();
                String string37 = parcel.readString();
                String string38 = parcel.readString();
                String string39 = parcel.readString();
                String string40 = parcel.readString();
                String string41 = parcel.readString();
                String string42 = parcel.readString();
                String string43 = parcel.readString();
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                String string44 = parcel.readString();
                Long lValueOf = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
                Long lValueOf2 = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
                Long lValueOf3 = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
                Long lValueOf4 = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
                Long lValueOf5 = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
                Long lValueOf6 = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
                String string45 = parcel.readString();
                String string46 = parcel.readString();
                String string47 = parcel.readString();
                ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
                boolean z2 = parcel.readInt() != 0;
                if (parcel.readInt() == 0) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                }
                boolean z3 = parcel.readInt() != 0;
                String string48 = parcel.readString();
                int i16 = parcel.readInt();
                String string49 = parcel.readString();
                int i17 = parcel.readInt();
                LinkedHashMap linkedHashMap6 = new LinkedHashMap(i17);
                int i18 = 0;
                while (i18 != i17) {
                    linkedHashMap6.put(parcel.readString(), parcel.readString());
                    i18++;
                    i17 = i17;
                }
                return new MenuRoute(string22, string23, string24, string25, z, string26, string27, string28, string29, string30, string31, string32, string33, string34, string35, string36, string37, string38, string39, string40, string41, string42, string43, arrayListCreateStringArrayList, string44, lValueOf, lValueOf2, lValueOf3, lValueOf4, lValueOf5, lValueOf6, string45, string46, string47, arrayListCreateStringArrayList2, z2, boolValueOf, z3, string48, i16, string49, linkedHashMap6, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 15:
                parcel.getClass();
                return new MessageCard(PersonalMessageCard.CREATOR.createFromParcel(parcel), parcel.readInt() != 0);
            case 16:
                parcel.getClass();
                return new MobileNumberCard(parcel.readString());
            case 17:
                parcel.getClass();
                return new MobileNumberInput(parcel.readString(), parcel.readString());
            case 18:
                parcel.getClass();
                return new PersonalMessageCard(Header.CREATOR.createFromParcel(parcel), parcel.readInt(), parcel.readInt() != 0);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                parcel.getClass();
                return new RatingRoute(parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.readString());
            case 20:
                parcel.getClass();
                RecipientType recipientTypeValueOf = RecipientType.valueOf(parcel.readString());
                String string50 = parcel.readString();
                boolean z4 = parcel.readInt() != 0;
                int i19 = parcel.readInt();
                ArrayList arrayList6 = new ArrayList(i19);
                int iA5 = 0;
                while (iA5 != i19) {
                    iA5 = com.swiggy.gandalf.widgets.v2.h.a(TextInput.CREATOR, parcel, arrayList6, iA5, 1);
                }
                return new RecipientOption(recipientTypeValueOf, string50, z4, arrayList6, parcel.readInt() == 0 ? null : MobileNumberInput.CREATOR.createFromParcel(parcel));
            case 21:
                parcel.getClass();
                Header headerCreateFromParcel = Header.CREATOR.createFromParcel(parcel);
                int i20 = parcel.readInt();
                ArrayList arrayList7 = new ArrayList(i20);
                int iA6 = 0;
                while (iA6 != i20) {
                    iA6 = com.swiggy.gandalf.widgets.v2.h.a(RecipientOption.CREATOR, parcel, arrayList7, iA6, 1);
                }
                return new RecipientToggleCard(headerCreateFromParcel, arrayList7);
            case 22:
                parcel.getClass();
                return new SearchAutoSuggestRoute(parcel.readString(), parcel.readString(), parcel.readString());
            case 23:
                parcel.getClass();
                return new SearchPreSearchRoute(parcel.readString(), parcel.readString());
            case 24:
                parcel.getClass();
                String string51 = parcel.readString();
                String string52 = parcel.readString();
                String string53 = parcel.readString();
                String string54 = parcel.readString();
                String string55 = parcel.readString();
                String string56 = parcel.readString();
                int i21 = parcel.readInt();
                LinkedHashMap linkedHashMap7 = new LinkedHashMap(i21);
                int i22 = 0;
                while (true) {
                    String string57 = parcel.readString();
                    String string58 = parcel.readString();
                    if (i22 == i21) {
                        return new SearchResultDeeplinkData(string51, string52, string53, string54, string55, string56, linkedHashMap7, string57, string58, parcel.readString(), parcel.readInt() != 0, parcel.readString());
                    }
                    linkedHashMap7.put(string57, string58);
                    i22++;
                }
                break;
            case 25:
                parcel.getClass();
                return new SearchResultRoute(parcel.readString(), parcel.readString(), parcel.readString());
            case 26:
                parcel.getClass();
                return new SearchRoute(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() == 0 ? null : SearchResultDeeplinkData.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readInt() != 0);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                parcel.getClass();
                return new TextInput(parcel.readString(), parcel.readString(), InputType.valueOf(parcel.readString()), parcel.readInt() != 0);
            case 28:
                parcel.getClass();
                return new ThemeColor(parcel.readString());
            default:
                parcel.getClass();
                return new ThemeItemStyle((GiftDimension) parcel.readParcelable(ThemeItemStyle.class.getClassLoader()), (GiftDimension) parcel.readParcelable(ThemeItemStyle.class.getClassLoader()));
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.f34615a) {
            case 0:
                return new ActionBarCard[i2];
            case 1:
                return new ActionButton[i2];
            case 2:
                return new CornerRadius[i2];
            case 3:
                return new CustomizeItemWidget[i2];
            case 4:
                return new DocPreviewRouteItem[i2];
            case 5:
                return new DocUploadStatusRouteItem[i2];
            case 6:
                return new GiftCardOrdersRoute[i2];
            case 7:
                return new GiftCardPreviewCard[i2];
            case 8:
                return new Header[i2];
            case 9:
                return new InstamartDiscoveryLandingEntity[i2];
            case 10:
                return new InstamartDiscoveryLandingRoute[i2];
            case 11:
                return new InstamartPrintPreviewRoute[i2];
            case 12:
                return new InstamartPrintUploadRoute[i2];
            case 13:
                return new LandingCollectionRoute[i2];
            case 14:
                return new MenuRoute[i2];
            case 15:
                return new MessageCard[i2];
            case 16:
                return new MobileNumberCard[i2];
            case 17:
                return new MobileNumberInput[i2];
            case 18:
                return new PersonalMessageCard[i2];
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new RatingRoute[i2];
            case 20:
                return new RecipientOption[i2];
            case 21:
                return new RecipientToggleCard[i2];
            case 22:
                return new SearchAutoSuggestRoute[i2];
            case 23:
                return new SearchPreSearchRoute[i2];
            case 24:
                return new SearchResultDeeplinkData[i2];
            case 25:
                return new SearchResultRoute[i2];
            case 26:
                return new SearchRoute[i2];
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new TextInput[i2];
            case 28:
                return new ThemeColor[i2];
            default:
                return new ThemeItemStyle[i2];
        }
    }
}
