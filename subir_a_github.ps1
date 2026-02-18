# Script para subir el proyecto a GitHub
# Navegar al directorio del proyecto
Set-Location "C:\Users\ferra\AndroidStudioProjects\Movies - copia"

# Verificar si ya existe el remote
$remoteExists = git remote -v | Select-String "origin"

if ($remoteExists) {
    Write-Host "Eliminando remote existente..."
    git remote remove origin
}

# Agregar el remote de GitHub
Write-Host "Agregando remote de GitHub..."
git remote add origin https://github.com/ferran216/Proyecto_Ana.git

# Agregar todos los archivos
Write-Host "Agregando archivos al staging..."
git add .

# Crear commit
Write-Host "Creando commit..."
git commit -m "Proyecto Movies - Version inicial con correcciones de Gradle"

# Subir a GitHub
Write-Host "Subiendo a GitHub..."
git branch -M main
git push -u origin main --force

Write-Host "¡Proyecto subido exitosamente a https://github.com/ferran216/Proyecto_Ana!"

