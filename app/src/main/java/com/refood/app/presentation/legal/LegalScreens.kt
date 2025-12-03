package com.refood.app.presentation.legal

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.refood.app.presentation.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TermsScreen(
    onBack: () -> Unit
) {
    // Color gris tipo text-gray-800 de Tailwind
    val textGray800 = androidx.compose.ui.graphics.Color(0xFF1F2937)
    
    Scaffold(
        containerColor = White,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Términos de Servicio",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = textGray800
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Volver",
                            tint = textGray800
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            Text(
                text = "Última actualización: 1 de Diciembre de 2025",
                fontSize = 12.sp,
                color = TextMedium
            )
            
            Spacer(modifier = Modifier.height(20.dp))
            
            SectionTitle("1. Aceptación de los Términos")
            SectionContent(
                """Al acceder y utilizar la aplicación ReFood, usted acepta estar sujeto a estos Términos de Servicio. Si no está de acuerdo con alguna parte de estos términos, no podrá acceder al servicio."""
            )
            
            SectionTitle("2. Descripción del Servicio")
            SectionContent(
                """ReFood es una plataforma que conecta a usuarios con restaurantes locales que ofrecen alimentos que de otro modo serían desperdiciados. Nuestro objetivo es reducir el desperdicio de alimentos mientras proporcionamos comida de calidad a precios reducidos."""
            )
            
            SectionTitle("3. Registro de Usuario")
            SectionContent(
                """Para utilizar nuestros servicios, debe crear una cuenta proporcionando información precisa y completa. Usted es responsable de mantener la confidencialidad de su cuenta y contraseña."""
            )
            
            SectionTitle("4. Uso del Servicio")
            SectionContent(
                """Usted se compromete a:
• No utilizar el servicio para fines ilegales
• No intentar acceder a áreas restringidas del sistema
• No interferir con el funcionamiento del servicio
• Proporcionar información veraz en sus pedidos"""
            )
            
            SectionTitle("5. Pedidos y Pagos")
            SectionContent(
                """Al realizar un pedido, usted acepta pagar el precio indicado incluyendo impuestos y cargos de envío. Los pagos se procesan a través de proveedores de pago seguros. ReFood no almacena información de tarjetas de crédito."""
            )
            
            SectionTitle("6. Cancelaciones y Reembolsos")
            SectionContent(
                """Las cancelaciones están sujetas a las políticas de cada restaurante. Los reembolsos, cuando apliquen, se procesarán dentro de 5-10 días hábiles al método de pago original."""
            )
            
            SectionTitle("7. Limitación de Responsabilidad")
            SectionContent(
                """ReFood actúa como intermediario entre usuarios y restaurantes. No somos responsables por la calidad de los alimentos, errores en pedidos o problemas de entrega más allá de nuestra esfera de control."""
            )
            
            SectionTitle("8. Modificaciones")
            SectionContent(
                """Nos reservamos el derecho de modificar estos términos en cualquier momento. Los cambios serán efectivos inmediatamente después de su publicación en la aplicación."""
            )
            
            SectionTitle("9. Contacto")
            SectionContent(
                """Para cualquier pregunta sobre estos Términos de Servicio, contáctenos en:
                
Email: legal@refood.com
Teléfono: +51 999 888 777"""
            )
            
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrivacyScreen(
    onBack: () -> Unit
) {
    // Color gris tipo text-gray-800 de Tailwind
    val textGray800 = androidx.compose.ui.graphics.Color(0xFF1F2937)
    
    Scaffold(
        containerColor = White,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Política de Privacidad",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = textGray800
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Volver",
                            tint = textGray800
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            Text(
                text = "Última actualización: 1 de Diciembre de 2025",
                fontSize = 12.sp,
                color = TextMedium
            )
            
            Spacer(modifier = Modifier.height(20.dp))
            
            SectionTitle("1. Información que Recopilamos")
            SectionContent(
                """Recopilamos la siguiente información:
• Información personal: nombre, email, teléfono
• Información de ubicación para entregas
• Historial de pedidos
• Preferencias de uso de la aplicación"""
            )
            
            SectionTitle("2. Uso de la Información")
            SectionContent(
                """Utilizamos su información para:
• Procesar y entregar sus pedidos
• Mejorar nuestros servicios
• Enviar notificaciones sobre sus pedidos
• Comunicaciones de marketing (con su consentimiento)
• Cumplir con obligaciones legales"""
            )
            
            SectionTitle("3. Compartir Información")
            SectionContent(
                """Compartimos su información únicamente con:
• Restaurantes asociados (para procesar pedidos)
• Repartidores (para realizar entregas)
• Proveedores de servicios de pago
• Autoridades cuando sea legalmente requerido"""
            )
            
            SectionTitle("4. Seguridad de Datos")
            SectionContent(
                """Implementamos medidas de seguridad técnicas y organizativas para proteger su información personal contra acceso no autorizado, alteración, divulgación o destrucción."""
            )
            
            SectionTitle("5. Cookies y Tecnologías Similares")
            SectionContent(
                """Utilizamos cookies y tecnologías similares para mejorar su experiencia, analizar el uso de la aplicación y personalizar el contenido."""
            )
            
            SectionTitle("6. Sus Derechos")
            SectionContent(
                """Usted tiene derecho a:
• Acceder a sus datos personales
• Rectificar información incorrecta
• Solicitar la eliminación de sus datos
• Oponerse al procesamiento de sus datos
• Portabilidad de datos"""
            )
            
            SectionTitle("7. Retención de Datos")
            SectionContent(
                """Conservamos sus datos personales mientras su cuenta esté activa o según sea necesario para proporcionarle servicios, cumplir con obligaciones legales y resolver disputas."""
            )
            
            SectionTitle("8. Menores de Edad")
            SectionContent(
                """Nuestros servicios no están dirigidos a menores de 18 años. No recopilamos intencionalmente información de menores."""
            )
            
            SectionTitle("9. Cambios a esta Política")
            SectionContent(
                """Podemos actualizar esta política periódicamente. Le notificaremos sobre cambios significativos a través de la aplicación o por email."""
            )
            
            SectionTitle("10. Contacto")
            SectionContent(
                """Para ejercer sus derechos o consultas sobre privacidad:
                
Email: privacidad@refood.com
Teléfono: +51 999 888 777
Dirección: Av. La Marina 2000, Lima, Perú"""
            )
            
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Spacer(modifier = Modifier.height(16.dp))
    Text(
        text = text,
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        color = TextDark
    )
    Spacer(modifier = Modifier.height(8.dp))
}

@Composable
private fun SectionContent(text: String) {
    Text(
        text = text,
        fontSize = 14.sp,
        color = TextMedium,
        lineHeight = 22.sp
    )
}
