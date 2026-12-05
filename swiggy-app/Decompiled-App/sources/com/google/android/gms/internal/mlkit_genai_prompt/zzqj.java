package com.google.android.gms.internal.mlkit_genai_prompt;

import android.graphics.Bitmap;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.genai.common.StreamingCallback;
import com.google.mlkit.genai.prompt.Candidate;
import com.google.mlkit.genai.prompt.CountTokensResponse;
import com.google.mlkit.genai.prompt.GenerateContentRequest;
import com.google.mlkit.genai.prompt.GenerateContentResponse;
import com.google.mlkit.genai.prompt.ImagePart;
import com.google.mlkit.genai.prompt.PromptPrefix;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class zzqj {

    @NotNull
    public static final zzqj zza = new zzqj();

    private zzqj() {
    }

    @NotNull
    public static final zzhr zzb(@NotNull GenerateContentRequest generateContentRequest, StreamingCallback streamingCallback, zzhn zzhnVar) throws GenAiException {
        String textString;
        generateContentRequest.getClass();
        ArrayList arrayList = new ArrayList();
        PromptPrefix promptPrefix = generateContentRequest.getZzg();
        if (promptPrefix == null || (textString = promptPrefix.getTextString()) == null) {
            textString = "";
        }
        if (generateContentRequest.getZzi().getTextString().length() + textString.length() > 32000) {
            throw new GenAiException("Input text length exceeds the limit. Please check the countTokens API.", null, 12);
        }
        ImagePart image = generateContentRequest.getZzf();
        if (image != null) {
            Bitmap bitmap = image.getBitmap();
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int iMin = Math.min(width, height);
            if (iMin > 768) {
                float f2 = 768.0f / iMin;
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) (width * f2), (int) (height * f2), false);
                if (bitmapCreateScaledBitmap != bitmap) {
                    bitmap.recycle();
                }
                bitmap = bitmapCreateScaledBitmap;
            }
            zzhl zzhlVarZzh = zzhl.zzh(0, bitmap);
            zzhlVarZzh.getClass();
            arrayList.add(zzhlVarZzh);
        }
        String textString2 = generateContentRequest.getZzi().getTextString();
        if (zzhnVar == null) {
            textString2 = textString.concat(String.valueOf(textString2));
        }
        zzhl zzhlVarZzi = zzhl.zzi(0, textString2);
        zzhlVarZzi.getClass();
        arrayList.add(zzhlVarZzi);
        zzqb zzqbVar = streamingCallback != null ? new zzqb(streamingCallback) : null;
        zzhq zzhqVarZzu = zzhr.zzu();
        zzhqVarZzu.zzb(CollectionsKt.E0(arrayList));
        zzhqVarZzu.zzm(generateContentRequest.getZza());
        zzhqVarZzu.zzn(generateContentRequest.getZzc());
        zzhqVarZzu.zzj(EmptyList.f87280a);
        zzhqVarZzu.zzl(1);
        zzhqVarZzu.zzk(generateContentRequest.getZze());
        zzhqVarZzu.zzg(2);
        zzhqVarZzu.zzf(2);
        zzhqVarZzu.zzc(generateContentRequest.getZzd());
        zzhqVarZzu.zzh(generateContentRequest.getZzb());
        if (zzqbVar != null) {
            zzhqVarZzu.zzq(zzqbVar);
        }
        if (zzhnVar != null) {
            zzhqVarZzu.zza(zzhnVar);
        }
        zzhr zzhrVarZzp = zzhqVarZzu.zzp();
        zzhrVarZzp.getClass();
        return zzhrVarZzp;
    }

    @NotNull
    public static final GenerateContentResponse zzc(@NotNull zzhs zzhsVar) {
        int i2;
        zzhsVar.getClass();
        zzki zzkiVarZzc = zzhsVar.zzc();
        zzkiVarZzc.getClass();
        List listS0 = CollectionsKt.s0(new zzqi(), zzkiVarZzc);
        HashSet hashSet = new HashSet();
        ArrayList<zzho> arrayList = new ArrayList();
        for (Object obj : listS0) {
            if (hashSet.add(((zzho) obj).zzd())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        for (zzho zzhoVar : arrayList) {
            String strZzd = zzhoVar.zzd();
            strZzd.getClass();
            int iZzb = zzhoVar.zzb();
            if (iZzb != 0) {
                i2 = 1;
                if (iZzb != 1) {
                    i2 = -100;
                }
            } else {
                i2 = 0;
            }
            arrayList2.add(Candidate.Companion.zza(strZzd, Integer.valueOf(i2)));
        }
        return GenerateContentResponse.Companion.zza(arrayList2);
    }

    @NotNull
    public final CountTokensResponse zza(@NotNull zzdk zzdkVar) {
        zzdkVar.getClass();
        return new CountTokensResponse(zzdkVar.zza());
    }
}
