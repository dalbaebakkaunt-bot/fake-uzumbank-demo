package com.fakeuzumbank

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.compose.ui.window.Dialog

private val Purple = Color(0xFF7625F5)
private val Background = Color(0xFF080808)
private val Panel = Color(0xFF202020)
private val Muted = Color(0xFF9B9B9F)

class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { DemoApp() } }
}

@Composable fun DemoApp() {
 var tab by remember { mutableStateOf("Главная") }
 var page by remember { mutableStateOf("") }
 var showTransfer by remember { mutableStateOf(false) }
 var amount by remember { mutableStateOf("37000") }
 var recipient by remember { mutableStateOf("Bayot K · 4726") }
 MaterialTheme(colorScheme = darkColorScheme(primary=Purple, background=Background, surface=Panel)) {
  Column(Modifier.fillMaxSize().background(Background)) {
   Row(Modifier.fillMaxWidth().padding(horizontal=18.dp, vertical=10.dp), horizontalArrangement=Arrangement.SpaceBetween) {
    Text("Fake UzumBank", color=Color.White, fontWeight=FontWeight.Bold, fontSize=18.sp)
    Text("DEMO", color=Color.White, modifier=Modifier.background(Purple, RoundedCornerShape(20.dp)).padding(horizontal=12.dp, vertical=4.dp), fontWeight=FontWeight.Bold)
   }
   Text("Демонстрационное приложение · реальные платежи недоступны", color=Color(0xFFFFD66B), fontSize=10.sp, modifier=Modifier.padding(horizontal=18.dp))
   when (page) {
    "Карта" -> CardPage(onBack={page=""}, onOpen={page=it})
    "Успешно" -> SuccessPage(amount,recipient,onClose={page="";tab="Главная"})
    else -> MainPage(tab, onOpen={page=it}, onTransfer={showTransfer=true})
   }
   Spacer(Modifier.weight(1f))
   NavigationBar(containerColor=Color(0xFF050505), contentColor=Color.White) {
    listOf("Главная","Переводы","QR","Платежи","Сообщения").forEach { item ->
     NavigationBarItem(selected=tab==item, onClick={ if(item=="QR") page="QR (демо)" else {tab=item;page=""} }, icon={ Icon(when(item){"Главная"->Icons.Default.CreditCard;"Переводы"->Icons.Default.ArrowForward;"QR"->Icons.Default.QrCode;"Платежи"->Icons.Default.Wallet;else->Icons.Default.Chat},null) }, label={Text(item,fontSize=10.sp)}, colors=NavigationBarItemDefaults.colors(selectedIconColor=Color.White,indicatorColor=Purple,unselectedIconColor=Muted,selectedTextColor=Color.White,unselectedTextColor=Muted))
    }
   }
  }
  if(showTransfer) Dialog(onDismissRequest={showTransfer=false}) { Surface(color=Panel,shape=RoundedCornerShape(24.dp)) {
   Column(Modifier.padding(22.dp), verticalArrangement=Arrangement.spacedBy(12.dp)) {
    Text("Демо-перевод",fontSize=22.sp,color=Color.White,fontWeight=FontWeight.Bold)
    Text("Получатель",color=Muted); OutlinedTextField(recipient,{recipient=it},singleLine=true)
    Text("Сумма в сумах",color=Muted); OutlinedTextField(amount,{amount=it.filter(Char::isDigit)},singleLine=true)
    Text("Это только симуляция. Деньги не перемещаются.",color=Color(0xFFFFD66B),fontSize=12.sp)
    Button(onClick={showTransfer=false;page="Успешно"},modifier=Modifier.fillMaxWidth(),colors=ButtonDefaults.buttonColors(containerColor=Purple)){Text("Показать подтверждение")}
    TextButton(onClick={showTransfer=false}){Text("Отмена")}
   }
  }}
 }
}

@Composable fun MainPage(tab:String,onOpen:(String)->Unit,onTransfer:()->Unit) {
 Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal=16.dp)) {
  Text(if(tab=="Главная") "Timur  ›" else tab, color=Color.White,fontSize=30.sp,fontWeight=FontWeight.Medium,modifier=Modifier.padding(vertical=26.dp))
  Surface(color=Panel,shape=RoundedCornerShape(26.dp),modifier=Modifier.fillMaxWidth().clickable{onTransfer()}) { Row(Modifier.padding(22.dp),horizontalArrangement=Arrangement.SpaceBetween){Text("Перевести на карту",color=Muted,fontSize=18.sp);Icon(Icons.Default.QrCodeScanner,null,tint=Color.White)} }
  if(tab=="Главная") {
   Row(Modifier.padding(vertical=22.dp),horizontalArrangement=Arrangement.spacedBy(10.dp)){ listOf("Выгодно с картой","Активируйте привилегии","Быстрая доставка").forEach { Surface(color=Purple,shape=RoundedCornerShape(20.dp),modifier=Modifier.weight(1f).height(110.dp)){Box(Modifier.padding(10.dp),contentAlignment=Alignment.BottomStart){Text(it,color=Color.White,fontSize=12.sp,fontWeight=FontWeight.Bold)}} } }
   Surface(color=Panel,shape=RoundedCornerShape(26.dp),modifier=Modifier.fillMaxWidth()) {
    Column(Modifier.padding(18.dp)) {
     Row(Modifier.fillMaxWidth().clickable{onOpen("Карта")},horizontalArrangement=Arrangement.SpaceBetween){Column{Text("UZUM  VISA",color=Purple,fontWeight=FontWeight.Black);Text("19 042,46 сум",color=Color.White,fontSize=23.sp);Text("•• 2122 · Карта DEMO",color=Muted)};Icon(Icons.Default.ChevronRight,null,tint=Muted)}
     Spacer(Modifier.height(18.dp)); Text("Откройте гибкий вклад",color=Color.White,fontSize=18.sp);Text("Снятие в любой момент",color=Muted)
     Spacer(Modifier.height(18.dp)); Button(onClick={onOpen("Карта")},modifier=Modifier.fillMaxWidth(),colors=ButtonDefaults.buttonColors(containerColor=Color.DarkGray)){Text("Все продукты")}
    }
   }
  }
  Spacer(Modifier.height(16.dp))
  val rows=if(tab=="Переводы") listOf("Себе" to "На карту","Международные переводы" to "Получить и отправить","По номеру счёта" to "Внутри Узбекистана","По реквизитам" to "Перевод или оплата","Обмен валют" to "Покупка и продажа","По номеру телефона" to "Система мгновенных платежей") else listOf("Кешбэк и привилегии" to "59 682 сум в этом году","Международные переводы" to "Получить и отправить","История операций" to "Поступления и расходы","Оплата телефона" to "99 790-78-55","Мой дом" to "Коммунальные услуги","Страхование" to "Автомобиля, Путешествий","Банкоматы" to "Найти ближайший","Избранное" to "Переводы и платежи","Курсы валют" to "На эту минуту")
  Surface(color=Panel,shape=RoundedCornerShape(26.dp),modifier=Modifier.fillMaxWidth()) {
   Column(Modifier.padding(vertical=8.dp)) { rows.forEach { (title,sub)-> Row(Modifier.fillMaxWidth().clickable{onOpen(title)}.padding(horizontal=18.dp, vertical=15.dp),verticalAlignment=Alignment.CenterVertically){Surface(color=Color(0xFF333333),shape=RoundedCornerShape(14.dp),modifier=Modifier.size(52.dp)){Box(contentAlignment=Alignment.Center){Icon(Icons.Default.Circle,null,tint=Muted)}};Column(Modifier.weight(1f).padding(start=16.dp)){Text(title,color=Color.White,fontSize=17.sp);Text(sub,color=Muted,fontSize=14.sp,modifier=Modifier.padding(top=4.dp))};Icon(Icons.Default.ChevronRight,null,tint=Muted)} } }
  }
 }
}

@Composable fun CardPage(onBack:()->Unit,onOpen:(String)->Unit) {
 Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp)) {
  Text("‹   Карта DEMO\n      Главная карта",color=Color.White,fontSize=22.sp,modifier=Modifier.clickable{onBack()}.padding(bottom=24.dp))
  Surface(color=Purple,shape=RoundedCornerShape(28.dp),modifier=Modifier.fillMaxWidth().height(250.dp)){Column(Modifier.padding(24.dp),verticalArrangement=Arrangement.SpaceBetween){Text("UZUM",fontSize=54.sp,color=Color(0xFFBE8CFF),fontWeight=FontWeight.Black);Spacer(Modifier.weight(1f));Text("19 042,46 сум",fontSize=25.sp,color=Color.White);Text("•• 2122                         VISA",fontSize=20.sp,color=Color.White)}}
  Row(Modifier.fillMaxWidth().padding(vertical=24.dp),horizontalArrangement=Arrangement.SpaceEvenly){listOf("Пополнить","Перевести","Оплатить").forEach{Column(horizontalAlignment=Alignment.CenterHorizontally){Button(onClick={onOpen(it)},colors=ButtonDefaults.buttonColors(containerColor=Purple),shape=RoundedCornerShape(50)){Text("→")};Text(it,color=Color.White)}}}
  listOf("Данные карты","История операций","Изменить ПИН-код","Заморозить карту","Справки и выписки","Вопросы и ответы","Банкоматы","Реквизиты счёта карты","Тарифы","Закрыть карту").forEach{Text(it+"     ›",color=Color.White,fontSize=18.sp,modifier=Modifier.fillMaxWidth().clickable{onOpen(it)}.padding(vertical=18.dp))}
 }
}

@Composable fun SuccessPage(amount:String,recipient:String,onClose:()->Unit) {
 Column(Modifier.fillMaxSize().background(Purple).padding(28.dp),verticalArrangement=Arrangement.SpaceBetween) {
  Column {Text("ГОТОВО",color=Color(0xFF9BFF62),fontSize=32.sp,fontWeight=FontWeight.Bold);Text("Перевели ${amount} сум",color=Color.White,fontSize=34.sp,fontWeight=FontWeight.Bold);Text(recipient,color=Color.White,fontSize=28.sp)}
  Column {Text("DEMO · Перевод не выполнен в банковской системе",color=Color.White,fontSize=12.sp);Button(onClick=onClose,modifier=Modifier.fillMaxWidth(),colors=ButtonDefaults.buttonColors(containerColor=Color(0xFF914DFF))){Text("Закрыть",color=Color.White)}}
 }
}
