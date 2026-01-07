# ---------- BUILD STAGE ----------
FROM node:18-alpine AS build
WORKDIR /app

COPY package.json package-lock.json ./
RUN npm install

COPY . .
RUN npm run build

# ---------- PRODUCTION STAGE ----------
FROM nginx:alpine
WORKDIR /usr/share/nginx/html

# Remove default nginx content
RUN rm -rf ./*

# CRA output = build/
COPY --from=build /app/build ./

# Nginx serves on port 80
EXPOSE 80

CMD ["nginx", "-g", "daemon off;"]